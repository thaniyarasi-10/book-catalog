package com.kovanlabs.bookcatalog.model;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "book")
public class BookModel {
    @Id
    private Long bookId;
    private String bookName;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate publishDate;


    public void setId(Long bookId) {
        this.bookId = bookId;
    }

    public Long getId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public LocalDate getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(LocalDate publishDate) {
        this.publishDate = publishDate;
    }

}
