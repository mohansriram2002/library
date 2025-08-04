package daointerface;

import model.Book;
import java.util.List;

public interface BookDAOInterface {
    boolean addBook(Book book);
    boolean updateBook(Book book);
    Book getBookById(int bookId);
    List<String> getAllAuthors();
    List<String> getAllGenres();
    List<String> getAllLanguages();
}
