package org.itk.spring_jdbc.repository;

import org.itk.spring_jdbc.entity.Book;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class BookDao {

    private final JdbcTemplate jdbcTemplate;

    public BookDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final String ADD_NEW =
            "INSERT INTO itk_books (title, author, publication_year) VALUES (?, ?, ?)";

    private static final String SELECT_ALL =
            "SELECT * FROM itk_books";

    private static final String SELECT_BY_ID =
            "SELECT * FROM itk_books WHERE id = ?";

    private static final String UPDATE_BY_ID =
            "UPDATE itk_books SET title = ?, author = ?, publication_year = ? WHERE id = ?";

    private static final String DELETE_BY_ID =
            "DELETE FROM itk_books WHERE id = ?";

    private final RowMapper<Book> rowMapper = (rs, rowNum) -> {
        return new Book(rs.getLong("id"), rs.getString("title"),
                rs.getString("author"), rs.getInt("publication_year"));
    };

    public void create(Book book) {
        jdbcTemplate.update(ADD_NEW, book.getTitle(), book.getAuthor(), book.getPublicationYear());
    }

    public Optional<Book> findById(Long id) {
        return jdbcTemplate.query(SELECT_BY_ID, new Object[]{id}, rowMapper).stream().findFirst();
    }

    public List<Book> findAll() {
        return jdbcTemplate.query(SELECT_ALL, rowMapper);
    }

    public void update(Long id, Book book) {
        jdbcTemplate.update(UPDATE_BY_ID, book.getTitle(), book.getAuthor(), book.getPublicationYear(), id);
    }

    public void delete(Long id) {
        jdbcTemplate.update(DELETE_BY_ID, id);
    }
}
