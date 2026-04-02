package org.itk.spring_jdbc;

import org.itk.spring_jdbc.entity.Book;
import org.itk.spring_jdbc.repository.BookDao;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.Resource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;

@JdbcTest
@SpringJUnitConfig(BookDao.class)
public class BookDaoTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private BookDao dao;

    @Autowired
    private ApplicationContext context;

    @BeforeEach
    void setUp() throws Exception {
        jdbcTemplate.execute("DELETE FROM itk_books");

        Resource resource = context.getResource("classpath:schema.sql");
        String sql = new String(Files.readAllBytes(Paths.get(resource.getURI())));
        jdbcTemplate.execute(sql);
    }

    @Test
    void testCreate() {

        Book book = new Book(1L, "book 1", "author 1", 2026);

        dao.create(book);

        List<Book> books = dao.findAll();
        assertEquals(1, books.size());
        assertEquals("book 1", books.get(0).getTitle());
        assertEquals("author 1", books.get(0).getAuthor());
        assertEquals(2026, books.get(0).getPublicationYear());
    }

    @Test
    void testfindById() {
        Book book = new Book(1L, "book 1", "author 1", 2026);

        dao.create(book);
        Long id = dao.findAll().get(0).getId();

        Optional<Book> selectedBook = dao.findById(id);
        assertTrue(selectedBook.isPresent());
        assertEquals("book 1", selectedBook.get().getTitle());
        assertEquals("author 1", selectedBook.get().getAuthor());
        assertEquals(2026, selectedBook.get().getPublicationYear());
    }

    @Test
    void testUpdate() {
        Book book = new Book(1L, "book 1", "author 1", 2026);
        dao.create(book);

        Long id = dao.findAll().get(0).getId();

        Book updatedBook = new Book(1L, "book 1 updated", "author 1 updated", 2026);
        dao.update(id, updatedBook);

        Optional<Book> selectedBook = dao.findById(id);
        assertTrue(selectedBook.isPresent());
        assertEquals("book 1 updated", selectedBook.get().getTitle());
        assertEquals("author 1 updated", selectedBook.get().getAuthor());
        assertEquals(2026, selectedBook.get().getPublicationYear());
    }

    @Test
    void testDelete() {
        Book book = new Book(1L, "book 1", "author 1", 2026);
        dao.create(book);

        Long id = dao.findAll().get(0).getId();

        dao.delete(id);

        List<Book> books = dao.findAll();
        assertTrue(books.isEmpty());
    }
}