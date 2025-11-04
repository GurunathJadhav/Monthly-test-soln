package com.aseuro.repository;// BookRepositoryCustom.java
import com.aseuro.payload.BookSearchResult;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;

public interface BookRepositoryCustom {
    Page<BookSearchResult> searchBooks(
        Double minRating,
        String authorName,
        Pageable pageable
    );
}
