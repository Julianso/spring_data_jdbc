package org.itk.spring_jdbc.service;

import org.itk.spring_jdbc.entity.Book;
import org.itk.spring_jdbc.exception.books.BookNotFoundException;
import org.itk.spring_jdbc.repository.BookDao;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookDao dao;

    public BookService(BookDao bookDao) {
        this.dao = bookDao;
    }

    public void createBook(Book book) {
        dao.create(book);
    }

    public Book findById(Long id) {
        Optional<Book> book = dao.findById(id);
        if(book.isEmpty()) {
            throw new BookNotFoundException();
        }
        return book.get();
    }

    public List<Book> findAll() {
        return dao.findAll();
    }

    public void update(Long id, Book book) {
        dao.update(id, book);
    }

    public void delete(Long id) {
        dao.delete(id);
    }
}
