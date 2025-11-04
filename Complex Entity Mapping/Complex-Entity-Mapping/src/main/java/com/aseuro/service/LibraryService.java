package com.aseuro.service;

import com.aseuro.entity.Author;
import com.aseuro.entity.Book;
import com.aseuro.entity.Review;
import com.aseuro.repository.AuthorRepository;
import com.aseuro.repository.BookRepository;
import com.aseuro.repository.ReviewRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class LibraryService {

    private final AuthorRepository authorRepo;
    private final BookRepository bookRepo;
    private final ReviewRepository reviewRepo;

    public LibraryService(AuthorRepository authorRepo, BookRepository bookRepo, ReviewRepository reviewRepo) {
        this.authorRepo = authorRepo;
        this.bookRepo = bookRepo;
        this.reviewRepo = reviewRepo;
    }

    @Transactional
    public Author createAuthor(String name) {
        return authorRepo.save(new Author(name));
    }

    @Transactional
    public Book createBook(String title, String isbn, List<Long> authorIds) {
        Book book = new Book(title, isbn);
        for (Long aid : authorIds) {
            authorRepo.findById(aid).ifPresent(book::addAuthor);
        }
        return bookRepo.save(book);
    }

    @Transactional
    public Review addReview(Long bookId, int rating, String comment) {
        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found"));
        Review r = new Review(rating, comment, Instant.now());
        book.addReview(r);
        // Because CascadeType.ALL is set, saving book will persist review; we save review directly too
        return reviewRepo.save(r);
    }

    public List<Book> listBooks() {
        // @Where on Book ensures soft-deleted books excluded
        return bookRepo.findAll();
    }

    public Optional<Book> findBook(Long id) {
        return bookRepo.findById(id);
    }

    @Transactional
    public void softDeleteBook(Long bookId) {
        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found"));
        // 1) Physically delete reviews (requirement: cascade delete). We remove them by clearing and deleting.
        if (!book.getReviews().isEmpty()) {
            // delete reviews physically
            reviewRepo.deleteAll(book.getReviews());
            book.getReviews().clear();
        }
        // 2) Set deletedAt on book (soft delete)
        book.setDeletedAt(Instant.now());
        bookRepo.save(book);
    }
}
