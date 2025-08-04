package daoimplementation;

import daointerface.BookDAOInterface;
import model.Book;
import com.library.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAOImpl implements BookDAOInterface {

    @Override
    public boolean addBook(Book book) {
        try (Connection conn = DBConnection.getConnection()) {
            int authorId = getAuthorId(conn, book.getAuthor());
            int genreId = getGenreId(conn, book.getGenre());
            int languageId = getLanguageId(conn, book.getLanguage());

            if (authorId == -1 || genreId == -1 || languageId == -1) {
                return false;
            }

            String sql = "INSERT INTO books (title, author_id, publisher, isbn, genre_id, language_id, publication_year, quantity_total, quantity_available, shelf_location) " +
                         "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, book.getTitle());
                ps.setInt(2, authorId);
                ps.setString(3, book.getPublisher());
                ps.setString(4, book.getIsbn());
                ps.setInt(5, genreId);
                ps.setInt(6, languageId);
                ps.setInt(7, book.getPublicationYear());
                ps.setInt(8, book.getQuantityTotal());
                ps.setInt(9, book.getQuantityAvailable());
                ps.setString(10, book.getShelfLocation());

                return ps.executeUpdate() > 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updateBook(Book book) {
        try (Connection conn = DBConnection.getConnection()) {
            int authorId = getAuthorId(conn, book.getAuthor());
            int genreId = getGenreId(conn, book.getGenre());
            int languageId = getLanguageId(conn, book.getLanguage());

            String sql = "UPDATE books SET title=?, author_id=?, publisher=?, isbn=?, genre_id=?, language_id=?, " +
                         "publication_year=?, quantity_total=?, quantity_available=?, shelf_location=? WHERE book_id=?";

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, book.getTitle());
                ps.setInt(2, authorId);
                ps.setString(3, book.getPublisher());
                ps.setString(4, book.getIsbn());
                ps.setInt(5, genreId);
                ps.setInt(6, languageId);
                ps.setInt(7, book.getPublicationYear());
                ps.setInt(8, book.getQuantityTotal());
                ps.setInt(9, book.getQuantityAvailable());
                ps.setString(10, book.getShelfLocation());
                ps.setInt(11, book.getBookId());

                return ps.executeUpdate() > 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Book getBookById(int bookId) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT b.book_id, b.title, a.author_name, b.publisher, b.isbn, " +
                         "g.genre_name, l.language_name, b.publication_year, b.quantity_total, " +
                         "b.quantity_available, b.shelf_location " +
                         "FROM books b " +
                         "JOIN authors a ON b.author_id = a.author_id " +
                         "JOIN genres g ON b.genre_id = g.genre_id " +
                         "JOIN languages l ON b.language_id = l.language_id " +
                         "WHERE b.book_id = ?";

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, bookId);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    Book book = new Book(
                        rs.getString("title"),
                        rs.getString("author_name"),
                        rs.getString("publisher"),
                        rs.getString("isbn"),
                        rs.getString("genre_name"),
                        rs.getString("language_name"),
                        rs.getInt("publication_year"),
                        rs.getInt("quantity_total"),
                        rs.getInt("quantity_available"),
                        rs.getString("shelf_location")
                    );
                    book.setBookId(rs.getInt("book_id"));
                    return book;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<String> getAllAuthors() {
        return fetchList("SELECT author_name FROM authors");
    }

    @Override
    public List<String> getAllGenres() {
        return fetchList("SELECT genre_name FROM genres");
    }

    @Override
    public List<String> getAllLanguages() {
        return fetchList("SELECT language_name FROM languages");
    }

    private List<String> fetchList(String sql) {
        List<String> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(rs.getString(1));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    private int getAuthorId(Connection conn, String authorName) throws SQLException {
        return getIdFromTable(conn, "authors", "author_id", "author_name", authorName);
    }

    private int getGenreId(Connection conn, String genreName) throws SQLException {
        return getIdFromTable(conn, "genres", "genre_id", "genre_name", genreName);
    }

    private int getLanguageId(Connection conn, String languageName) throws SQLException {
        return getIdFromTable(conn, "languages", "language_id", "language_name", languageName);
    }

    private int getIdFromTable(Connection conn, String table, String idCol, String nameCol, String value) throws SQLException {
        String sql = "SELECT " + idCol + " FROM " + table + " WHERE " + nameCol + " = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, value);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(idCol);
        }
        return -1;
    }
}
