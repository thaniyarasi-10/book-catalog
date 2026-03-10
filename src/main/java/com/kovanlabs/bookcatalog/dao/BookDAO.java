package com.kovanlabs.bookcatalog.dao;


import com.kovanlabs.bookcatalog.model.BookModel;

import java.util.List;

public interface BookDAO {
    String createBook(BookModel bookModel);
    List<BookModel> readBook();
    String updateBook(BookModel bookModel);
    String deleteBook(int bookId);

}
