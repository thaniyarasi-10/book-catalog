package com.kovanlabs.bookcatalog.service;

import com.kovanlabs.bookcatalog.dao.BookDAO;
import com.kovanlabs.bookcatalog.model.BookModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    BookDAO bookDAO;

    public String createBook(BookModel bookModel){
        return bookDAO.createBook(bookModel);
    }

    public List<BookModel> readBook(){
        return bookDAO.readBook();
    }

    public String updateBook(BookModel bookModel){
        return bookDAO.updateBook(bookModel);
    }

    public String deleteBook(int bookId){
        return bookDAO.deleteBook(bookId);
    }

}
