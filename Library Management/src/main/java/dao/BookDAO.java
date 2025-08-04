package dao;

import model.Book;
import com.library.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    public boolean addBook(Book book) {
        boolean isSuccess = false;

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                System.out.println("Database connection failed.");
                return false;
            }

            int authorId = getAuthorId(conn, book.getAuthor());
            int genreId = getGenreId(conn, book.getGenre());
            int languageId = getLanguageId(conn, book.getLanguage());

            if (authorId == -1 || genreId == -1 || languageId == -1) {
                System.out.println("Failed to resolve author/genre/language.");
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

                isSuccess = ps.executeUpdate() > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return isSuccess;
    }

    public boolean updateBook(Book book) {
        boolean updated = false;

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

                updated = ps.executeUpdate() > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return updated;
    }

    public Book getBookById(int bookId) {
        Book book = null;
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT b.book_id, b.title, a.author_name, b.publisher, b.isbn, " +
                         "g.genre_name, l.language_name, b.publication_year, b.quantity_total, " +
                         "b.quantity_available, b.shelf_location " +
                         "FROM books b " +
                         "JOIN authors a ON b.author_id = a.author_id " +
                         "JOIN genres g ON b.genre_id = g.genre_id " +
                         "JOIN languages l ON b.language_id = l.language_id " +
                         "WHERE b.book_id = ?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, bookId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                book = new Book(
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
                book.setBookId(rs.getInt("book_id"));  // set ID separately
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return book;
    }


    public List<String> getAllAuthors() {
        List<String> authors = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT author_name FROM authors";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                authors.add(rs.getString("author_name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return authors;
    }

    public List<String> getAllGenres() {
        List<String> genres = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT genre_name FROM genres";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                genres.add(rs.getString("genre_name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return genres;
    }

    public List<String> getAllLanguages() {
        List<String> languages = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT language_name FROM languages";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                languages.add(rs.getString("language_name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return languages;
    }

    private int getAuthorId(Connection conn, String authorName) throws SQLException {
        String sql = "SELECT author_id FROM authors WHERE author_name = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, authorName);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("author_id");
            }
        }
        return -1;
    }

    private int getGenreId(Connection conn, String genreName) throws SQLException {
        String sql = "SELECT genre_id FROM genres WHERE genre_name = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, genreName);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("genre_id");
            }
        }
        return -1;
    }

    private int getLanguageId(Connection conn, String languageName) throws SQLException {
        String sql = "SELECT language_id FROM languages WHERE language_name = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, languageName);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("language_id");
            }
        }
        return -1;
    }
}
