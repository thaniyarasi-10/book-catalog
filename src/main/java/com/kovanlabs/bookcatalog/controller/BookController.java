package com.kovanlabs.bookcatalog.controller;

import com.kovanlabs.bookcatalog.model.BookModel;
import com.kovanlabs.bookcatalog.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    BookService bookService;

    @PostMapping
    public String createBook(@RequestBody BookModel bookModel){
        return bookService.createBook(bookModel);
    }

    @GetMapping
    public List<BookModel> readBook(){
        return bookService.readBook();
    }

    @PutMapping
    public String updateBook(@RequestBody BookModel bookModel){
        return bookService.updateBook(bookModel);
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id){
        return bookService.deleteBook(id);
    }
}