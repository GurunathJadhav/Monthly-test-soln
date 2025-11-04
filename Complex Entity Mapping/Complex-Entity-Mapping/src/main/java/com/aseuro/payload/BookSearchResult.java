package com.aseuro.payload;

import java.time.LocalDate;

public class BookSearchResult {
    private Long id;
    private String title;
    private String isbn;
    private LocalDate publishedDate;
    private Long authorCount;
    private Double averageRating;
    private Integer relevanceScore;

    public BookSearchResult(Long id, String title, String isbn, LocalDate publishedDate,
                            Long authorCount, Double averageRating, Integer relevanceScore) {
        this.id = id;
        this.title = title;
        this.isbn = isbn;
        this.publishedDate = publishedDate;
        this.authorCount = authorCount;
        this.averageRating = averageRating;
        this.relevanceScore = relevanceScore;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getIsbn() { return isbn; }
    public LocalDate getPublishedDate() { return publishedDate; }
    public Long getAuthorCount() { return authorCount; }
    public Double getAverageRating() { return averageRating; }
    public Integer getRelevanceScore() { return relevanceScore; }
}
