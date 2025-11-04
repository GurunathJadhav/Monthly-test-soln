package com.aseuro.repository.impl;

import com.aseuro.payload.BookSearchResult;
import com.aseuro.repository.BookRepositoryCustom;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class BookRepositoryImpl implements BookRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Page<BookSearchResult> searchBooks(Double minRating, String authorName, Pageable pageable) {

        String baseSql = """
            SELECT 
                b.id AS book_id,
                b.title AS title,
                b.isbn AS isbn,
                COUNT(DISTINCT ba.author_id) AS author_count,
                COALESCE(AVG(r.rating), 0) AS avg_rating,
                (
                    (CASE WHEN :minRating IS NOT NULL AND AVG(r.rating) >= :minRating THEN 1 ELSE 0 END) +
                    (CASE WHEN :authorName IS NOT NULL 
                        AND LOWER(MAX(a.name)) LIKE LOWER(CONCAT('%', :authorName, '%')) 
                        THEN 1 ELSE 0 END)
                ) AS relevance_score
            FROM book b
            LEFT JOIN book_author ba ON b.id = ba.book_id
            LEFT JOIN author a ON a.id = ba.author_id
            LEFT JOIN review r ON b.id = r.book_id
            WHERE b.deleted_at IS NULL
        """;

        if (minRating != null)
            baseSql += " AND EXISTS (SELECT 1 FROM review rr WHERE rr.book_id=b.id GROUP BY rr.book_id HAVING AVG(rr.rating) >= :minRating)";
        if (authorName != null)
            baseSql += " AND LOWER(a.name) LIKE LOWER(CONCAT('%', :authorName, '%'))";

        baseSql += """
            GROUP BY b.id, b.title, b.isbn
            ORDER BY relevance_score DESC
        """;

        Query query = entityManager.createNativeQuery(baseSql);

        if (minRating != null) query.setParameter("minRating", minRating);
        if (authorName != null) query.setParameter("authorName", authorName);

        int total = query.getResultList().size();
        query.setFirstResult((int) pageable.getOffset());
        query.setMaxResults(pageable.getPageSize());

        List<Object[]> rows = query.getResultList();
        List<BookSearchResult> results = new ArrayList<>();

        for (Object[] row : rows) {
            results.add(new BookSearchResult(
                    ((Number) row[0]).longValue(),
                    (String) row[1],
                    (String) row[2],
                    null,
                    ((Number) row[3]).longValue(),
                    ((Number) row[4]).doubleValue(),
                    ((Number) row[5]).intValue()
            ));
        }

        return new PageImpl<>(results, pageable, total);
    }
}
