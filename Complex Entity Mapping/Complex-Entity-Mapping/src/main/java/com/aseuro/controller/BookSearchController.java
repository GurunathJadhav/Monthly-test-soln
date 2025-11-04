package com.aseuro.controller;

import com.aseuro.payload.BookSearchResult;
import com.aseuro.repository.BookRepositoryCustom;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/books")
public class BookSearchController {

    private final BookRepositoryCustom bookRepository;

    public BookSearchController(BookRepositoryCustom bookRepository) {
        this.bookRepository = bookRepository;
    }

    @GetMapping("/search")
    public Page<BookSearchResult> searchBooks(
            @RequestParam(required = false) Double minRating,
            @RequestParam(required = false) String authorName,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);


        return bookRepository.searchBooks(minRating, authorName, pageable);
    }
}
