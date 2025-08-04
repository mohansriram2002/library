<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.ViewBook" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Book List - Library Management</title>
    <link rel="stylesheet" href="css/viewBook.css">
    <link rel="stylesheet" href="css/nav.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>

<body>

<nav class="navbar">
    <a href="home.jsp" class="home-link"><i class="fa fa-home"></i></a>
    <div class="logo">Library System</div>
    <a href="LoginLibraryUser.jsp" class="logout-btn">Logout</a>
</nav>

<div class="container">
    <h2 class="book-list-title">Books</h2>

    <form method="get" action="viewBooks">
        <div class="section-wrapper">
            <div class="filter-section">
                <select name="genre">
                    <option value="">Filter by Genre</option>
                    <%
                        List<String> genres = (List<String>) request.getAttribute("genres");
                        String genreParam = request.getParameter("genre");
                        if (genres != null) {
                            for (String genre : genres) {
                    %>
                    <option value="<%= genre %>" <%= genre.equals(genreParam) ? "selected" : "" %>><%= genre %></option>
                    <%      }
                        }
                    %>
                </select>

                <select name="language">
                    <option value="">Filter by Language</option>
                    <%
                        List<String> languages = (List<String>) request.getAttribute("languages");
                        String langParam = request.getParameter("language");
                        if (languages != null) {
                            for (String lang : languages) {
                    %>
                    <option value="<%= lang %>" <%= lang.equals(langParam) ? "selected" : "" %>><%= lang %></option>
                    <%      }
                        }
                    %>
                </select>

                <select name="author">
                    <option value="">Filter by Author</option>
                    <%
                        List<String> authors = (List<String>) request.getAttribute("authors");
                        String authorParam = request.getParameter("author");
                        if (authors != null) {
                            for (String author : authors) {
                    %>
                    <option value="<%= author %>" <%= author.equals(authorParam) ? "selected" : "" %>><%= author %></option>
                    <%      }
                        }
                    %>
                </select>

                <button type="submit" class="btn">Apply Filters</button>
                <a href="viewBooks" class="btn">Reset Filters</a>
            </div>

          <!-- Search Section -->
			<div class="search-section">
			    <input type="text" name="title" placeholder="Search by Title..." 
			           value="<%= request.getParameter("title") != null ? request.getParameter("title") : "" %>">
			    <input type="text" name="isbn" placeholder="Search by ISBN..." 
			           value="<%= request.getParameter("isbn") != null ? request.getParameter("isbn") : "" %>">
			    <button type="submit" class="btn">Search</button>
			    <a href="viewBooks" class="btn">Reset Search</a>
			</div>

        </div>
    </form>

    <div class="table-wrapper">
        <table border="1" cellpadding="10" cellspacing="0">
            <thead>
            <tr>
                <th>Title</th><th>Author</th><th>Publisher</th><th>ISBN</th>
                <th>Genre</th><th>Language</th><th>Publication Year</th>
                <th>Total Quantity</th><th>Available Quantity</th><th>Shelf Location</th><th>Actions</th>
            </tr>
            </thead>
            <tbody>
            <%
                List<ViewBook> bookList = (List<ViewBook>) request.getAttribute("bookList");
                if (bookList != null && !bookList.isEmpty()) {
                    for (ViewBook book : bookList) {
            %>
            <tr>
                <td><%= book.getTitle() %></td>
                <td><%= book.getAuthor() %></td>
                <td><%= book.getPublisher() %></td>
                <td><%= book.getIsbn() %></td>
                <td><%= book.getGenre() %></td>
                <td><%= book.getLanguage() %></td>
                <td><%= book.getPublicationYear() %></td>
                <td><%= book.getQuantityTotal() %></td>
                <td><%= book.getQuantityAvailable() %></td>
                <td><%= book.getShelfLocation() %></td>
                <td style="text-align: center;">
                    <div style="display: flex; flex-direction: row; gap: 10px; justify-content: center;">
                        <a href="LoadBookFormServlet?id=<%= book.getBookId() %>&edit=true" class="btn-icon" title="Edit">
                            <i class="fas fa-edit"></i>
                        </a>
                        <a href="deleteBook?id=<%= book.getBookId() %>" class="btn-icon" title="Delete"
                           onclick="return confirm('Are you sure you want to delete this book?');">
                            <i class="fas fa-trash-alt"></i>
                        </a>
                    </div>
                </td>
            </tr>
            <%  }
                } else {
            %>
            <tr>
                <td colspan="11" style="text-align:center;">No Books Found</td>
            </tr>
            <% } %>
            </tbody>
        </table>
    </div>

</div>
</body>
</html>
