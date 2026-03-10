package com.kovanlabs.bookcatalog.dao;

import com.kovanlabs.bookcatalog.model.BookModel;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class BookDAOImpl implements BookDAO {

    @Autowired
    private SessionFactory sessionFactory;
    @Override
    public String createBook(BookModel bookModel){
        Session session= sessionFactory.getCurrentSession();
        session.save(bookModel);

        return  "Book added";
    }

    @Override
    public List<BookModel> readBook(){
        Session session=sessionFactory.getCurrentSession();
        return session.createQuery("from BookModel ", BookModel.class).list(); //createQuery(String query, Class resultType)
    }

    @Override
    public String updateBook(BookModel bookModel) {
        Session session= sessionFactory.getCurrentSession();
        session.update(bookModel);
        return "Book updated";
    }

    @Override
    public String deleteBook(int bookId){
        Session session= sessionFactory.getCurrentSession();
        BookModel bookModel= session.get(BookModel.class,bookId); //get(EntityClass, PrimaryKey)
        if(bookModel != null){
            session.delete(bookModel);
        }
        return "Book deleted";
    }

}

