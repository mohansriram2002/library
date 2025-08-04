<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="model.Book" %>

<%
    Book book = (Book) request.getAttribute("book");
    boolean editMode = request.getAttribute("editMode") != null;
    List<String> authors = (List<String>) request.getAttribute("authors");
    List<String> genres = (List<String>) request.getAttribute("genres");
    List<String> languages = (List<String>) request.getAttribute("languages");
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title><%= editMode ? "Edit Book" : "Add Book" %> - Library Management</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="css/addBook.css">
    <link rel="stylesheet" href="css/nav.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">

</head>
<body>


<nav class="navbar">
  <a href="home.jsp" class="home-link" title="Home"><i class="fa-solid fa-house"></i></a>
  <div class="logo">Library System</div>
  <a href="LoginLibraryUser.jsp" class="logout-btn">Logout</a>
</nav>


<div class="container">
    <div style="display: flex; justify-content: space-between; align-items: center;">
        <h2><%= editMode ? "Edit Book" : "Add Book" %></h2>
        <% if (editMode) { %>
            <a href="viewBooks" title="Cancel Edit" style="font-size: 22px; color: red; text-decoration: none;">
                <i class="fa fa-times-circle"></i> Exit
            </a>
        <% } %>
    </div>

    <form action="<%= editMode ? "UpdateBookServlet" : "AddBookServlet" %>" method="post" class="book-form">
        <% if (editMode && book != null) { %>
            <input type="hidden" name="book_id" value="<%= book.getBookId() %>">
        <% } %>

        <div class="form-columns">
            <!-- Left Column -->
            <div class="form-column">
                <div class="form-group">
                    <label>Title:</label>
                    <input type="text" name="title" value="<%= book != null ? book.getTitle() : "" %>" required>
                </div>

                <div class="form-group">
                    <label>Author:</label>
                    <select name="author" required>
                        <option value="">--Select Author--</option>
                        <% for (String author : authors) { %>
                            <option value="<%= author %>" <%= (book != null && author.equals(book.getAuthor())) ? "selected" : "" %>><%= author %></option>
                        <% } %>
                    </select>
                </div>

                <div class="form-group">
                    <label>Publisher:</label>
                    <input type="text" name="publisher" value="<%= book != null ? book.getPublisher() : "" %>">
                </div>

                <div class="form-group">
                    <label>ISBN:</label>
                    <input type="text" name="isbn" value="<%= book != null ? book.getIsbn() : "" %>" required>
                </div>

                <div class="form-group">
                    <label>Genre:</label>
                    <select name="genre" required>
                        <option value="">--Select Genre--</option>
                        <% for (String genre : genres) { %>
                            <option value="<%= genre %>" <%= (book != null && genre.equals(book.getGenre())) ? "selected" : "" %>><%= genre %></option>
                        <% } %>
                    </select>
                </div>
            </div>

            <!-- Right Column -->
            <div class="form-column">
                <div class="form-group">
                    <label>Language:</label>
                    <select name="language" required>
                        <option value="">--Select Language--</option>
                        <% for (String lang : languages) { %>
                            <option value="<%= lang %>" <%= (book != null && lang.equals(book.getLanguage())) ? "selected" : "" %>><%= lang %></option>
                        <% } %>
                    </select>
                </div>

                <div class="form-group">
                    <label>Publication Year:</label>
                    <input type="number" name="publication_year" value="<%= book != null ? book.getPublicationYear() : "" %>" required>
                </div>

                <div class="form-group">
                    <label>Total Quantity:</label>
                    <input type="number" name="quantity_total" min="0" value="<%= book != null ? book.getQuantityTotal() : "" %>" required>
                </div>

                <div class="form-group">
                    <label>Shelf Location:</label>
                    <input type="text" name="shelf_location" value="<%= book != null ? book.getShelfLocation() : "" %>" required>
                </div>
            </div>
        </div>

        <div class="form-buttons">
            <button type="submit" class="add-button"><%= editMode ? "Update Book" : "Add Book" %></button>
        </div>
    </form>
</div>

</body>
</html>
