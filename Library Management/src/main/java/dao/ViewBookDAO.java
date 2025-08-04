package dao;

import model.ViewBook;
import com.library.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ViewBookDAO {

    public List<ViewBook> getFilteredBooks(String genre, String language, String author, String titleSearch, String isbnSearch) {
        List<ViewBook> books = new ArrayList<>();

        StringBuilder sql = new StringBuilder(
            "SELECT b.book_id, b.title, a.author_name, b.publisher, b.isbn, " +
            "g.genre_name, l.language_name, b.publication_year, b.quantity_total, " +
            "b.quantity_available, b.shelf_location FROM books b " +
            "JOIN authors a ON b.author_id = a.author_id " +
            "JOIN genres g ON b.genre_id = g.genre_id " +
            "JOIN languages l ON b.language_id = l.language_id WHERE 1=1"
        );

        List<Object> params = new ArrayList<>();

        if (genre != null && !genre.isEmpty()) {
            sql.append(" AND g.genre_name = ?");
            params.add(genre);
        }
        if (language != null && !language.isEmpty()) {
            sql.append(" AND l.language_name = ?");
            params.add(language);
        }
        if (author != null && !author.isEmpty()) {
            sql.append(" AND a.author_name = ?");
            params.add(author);
        }
        if (titleSearch != null && !titleSearch.isEmpty()) {
            sql.append(" AND LOWER(b.title) LIKE ?");
            params.add("%" + titleSearch.toLowerCase() + "%");
        }
        if (isbnSearch != null && !isbnSearch.isEmpty()) {
            sql.append(" AND b.isbn LIKE ?");
            params.add("%" + isbnSearch + "%");
        }

        sql.append(" ORDER BY b.title ASC");

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                ViewBook book = new ViewBook(
                    rs.getInt("book_id"), rs.getString("title"), rs.getString("author_name"),
                    rs.getString("publisher"), rs.getString("isbn"), rs.getString("genre_name"),
                    rs.getString("language_name"), rs.getInt("publication_year"),
                    rs.getInt("quantity_total"), rs.getInt("quantity_available"),
                    rs.getString("shelf_location")
                );
                books.add(book);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return books;
    }

    public ViewBook getBookById(int bookId) {
        ViewBook book = null;
        String sql = "SELECT b.book_id, b.title, a.author_name, b.publisher, b.isbn, " +
                     "g.genre_name, l.language_name, b.publication_year, b.quantity_total, " +
                     "b.quantity_available, b.shelf_location " +
                     "FROM books b " +
                     "JOIN authors a ON b.author_id = a.author_id " +
                     "JOIN genres g ON b.genre_id = g.genre_id " +
                     "JOIN languages l ON b.language_id = l.language_id " +
                     "WHERE b.book_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, bookId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                book = new ViewBook(
                    rs.getInt("book_id"), rs.getString("title"), rs.getString("author_name"),
                    rs.getString("publisher"), rs.getString("isbn"), rs.getString("genre_name"),
                    rs.getString("language_name"), rs.getInt("publication_year"),
                    rs.getInt("quantity_total"), rs.getInt("quantity_available"),
                    rs.getString("shelf_location")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return book;
    }

    public void deleteBook(int bookId) {
        String sql = "DELETE FROM books WHERE book_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, bookId);
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
