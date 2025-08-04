package model;

public class Book {
    private int bookId;
    private String title;
    private String author;
    private String publisher;
    private String isbn;
    private String genre;
    private String language;
    private int publicationYear;
    private int quantityTotal;
    private int quantityAvailable;
    private String shelfLocation;

    
    public Book() {
    }

   
    public Book(String title, String author, String publisher, String isbn, String genre,
                String language, int publicationYear, int quantityTotal,
                int quantityAvailable, String shelfLocation) {
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.isbn = isbn;
        this.genre = genre;
        this.language = language;
        this.publicationYear = publicationYear;
        this.quantityTotal = quantityTotal;
        this.quantityAvailable = quantityAvailable;
        this.shelfLocation = shelfLocation;
    }

   
    public int getBookId() {
        return bookId;
    }
    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPublisher() {
        return publisher;
    }
    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public String getIsbn() {
        return isbn;
    }
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getGenre() {
        return genre;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getLanguage() {
        return language;
    }
    public void setLanguage(String language) {
        this.language = language;
    }

    public int getPublicationYear() {
        return publicationYear;
    }
    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public int getQuantityTotal() {
        return quantityTotal;
    }
    public void setQuantityTotal(int quantityTotal) {
        this.quantityTotal = quantityTotal;
    }

    public int getQuantityAvailable() {
        return quantityAvailable;
    }
    public void setQuantityAvailable(int quantityAvailable) {
        this.quantityAvailable = quantityAvailable;
    }

    public String getShelfLocation() {
        return shelfLocation;
    }
    public void setShelfLocation(String shelfLocation) {
        this.shelfLocation = shelfLocation;
    }
}
