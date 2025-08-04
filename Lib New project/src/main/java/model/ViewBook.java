package model;

public class ViewBook {
    private int bookId;
    private String title, author, publisher, isbn, genre, language, shelfLocation;
    private int publicationYear, quantityTotal, quantityAvailable;

    public ViewBook(int bookId, String title, String author, String publisher, String isbn,
                    String genre, String language, int publicationYear,
                    int quantityTotal, int quantityAvailable, String shelfLocation) {
        this.bookId = bookId;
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
    public String getTitle() { 
    	return title; 
    }
    public String getAuthor() { 
    	return author; 
    }
    public String getPublisher() { 
    	return publisher; 
    }
    public String getIsbn() { 
    	return isbn; 
    }
    public String getGenre() { 
    	return genre; 
    }
    public String getLanguage() { 
    	return language; 
    }
    public int getPublicationYear() { 
    	return publicationYear; 
    }
    public int getQuantityTotal() { 
    	return quantityTotal; 
    }
    public int getQuantityAvailable() { 
    	return quantityAvailable; 
    }
    public String getShelfLocation() { 
    	return shelfLocation; 
    }
}