package com.aseuro.controller;

import com.aseuro.entity.Author;
import com.aseuro.entity.Book;
import com.aseuro.entity.Review;
import com.aseuro.service.LibraryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/library")
public class LibraryController {

    private final LibraryService service;
    public LibraryController(LibraryService service) { this.service = service; }

    @PostMapping("/authors")
    public Author createAuthor(@RequestBody Map<String,String> body) {
        return service.createAuthor(body.get("name"));
    }

    @PostMapping("/books")
    public Book createBook(@RequestBody Map<String,Object> body) {
        String title = (String) body.get("title");
        String isbn = (String) body.get("isbn");
        List<Integer> authorIdsInt = (List<Integer>) body.get("authorIds");
        List<Long> authorIds = authorIdsInt.stream().map(Integer::longValue).toList();
        return service.createBook(title, isbn, authorIds);
    }

    @PostMapping("/books/{bookId}/reviews")
    public Review addReview(@PathVariable Long bookId, @RequestBody Map<String,Object> body) {
        int rating = (Integer) body.get("rating");
        String comment = (String) body.get("comment");
        return service.addReview(bookId, rating, comment);
    }

    @GetMapping("/books")
    public List<Book> listBooks() {
        return service.listBooks();
    }

    @DeleteMapping("/books/{bookId}")
    public ResponseEntity<?> softDeleteBook(@PathVariable Long bookId) {
        service.softDeleteBook(bookId);
        return ResponseEntity.ok().build();
    }

}
