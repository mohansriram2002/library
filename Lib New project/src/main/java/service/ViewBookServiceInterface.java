package service;

import model.ViewBook;
import java.util.List;

public interface ViewBookServiceInterface {
    List<ViewBook> getFilteredBooks(String genre, String language, String author, String titleSearch, String isbnSearch);
    void deleteBook(int bookId);
}
