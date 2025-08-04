<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="dao.BookLookupDAO" %>
<%@ page import="java.util.*" %>
<%@ page import="model.AddRecords" %>
<%@ page import="java.text.SimpleDateFormat" %>

<%
    AddRecords record = (AddRecords) request.getAttribute("record");
    boolean editMode = request.getAttribute("editMode") != null && (Boolean) request.getAttribute("editMode");
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    String isbn = "";
    if (editMode && record != null) {
        isbn = record.getIsbn();
    } else if (request.getParameter("isbn") != null) {
        isbn = request.getParameter("isbn");
    }

    String bookTitle = "";
    if (!isbn.isEmpty()) {
        bookTitle = new BookLookupDAO().getBookTitleByISBN(isbn);
    }

    // Preserve values when reloading after Check Book Title
    String borrowerName = "";
    String borrowerContact = "";
    String borrowDateStr = "";

    if (!editMode) {
        borrowerName = request.getParameter("borrower_name") != null ? request.getParameter("borrower_name") : "";
        borrowerContact = request.getParameter("borrower_contact") != null ? request.getParameter("borrower_contact") : "";
        borrowDateStr = request.getParameter("borrow_date") != null ? request.getParameter("borrow_date") : "";
    }

    String error = (String) request.getAttribute("error");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title><%= editMode ? "Edit Borrow Record" : "Add Borrow Record" %></title>
    <link rel="stylesheet" href="css/nav.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
    <style>
        body {
    font-family: Arial, sans-serif;
   
    margin: 0;
    padding: 0;
    background: url('../image/img2.jpg') no-repeat center center fixed;
    background-size: cover;
}

        .form-container {
            max-width: 500px;
            margin: 120px auto;
            padding: 30px 40px;
           
            border-radius: 12px;
            box-shadow: 0 6px 15px rgba(0, 0, 0, 0.1);
        }

        h2 {
            text-align: center;
            color: #333333;
            margin-bottom: 25px;
            font-size: 24px;
        }

        label {
            display: block;
            margin-top: 15px;
            font-weight: 600;
            color: #444;
            font-size: 14px;
        }

        input[type="text"],
        input[type="date"] {
            width: 100%;
            padding: 10px 12px;
            margin-top: 6px;
            border: 1px solid #ccc;
            border-radius: 6px;
            font-size: 14px;
            transition: border 0.3s ease;
        }

        input[type="text"]:focus,
        input[type="date"]:focus {
            border-color: #007bff;
            outline: none;
        }

        button[type="submit"],
        .check-title-btn {
            margin-top: 15px;
            width: 100%;
            padding: 12px;
            background-color: #007bff;
            color: #fff;
            font-size: 16px;
            font-weight: bold;
            border: none;
            border-radius: 8px;
            cursor: pointer;
            transition: background-color 0.3s ease;
        }

        button[type="submit"]:hover,
        .check-title-btn:hover {
            background-color: #0056b3;
        }

        .error {
            background-color: #ffe0e0;
            color: #a94442;
            padding: 10px 15px;
            border-radius: 6px;
            border: 1px solid #f5c6cb;
            margin-bottom: 15px;
            font-size: 14px;
        }
    </style>
</head>
<body>

<nav class="navbar">
  <a href="home.jsp" class="home-link"><i class="fa fa-home"></i></a>
  <div class="logo">Library System</div>
  <a href="LoginLibraryUser.jsp" class="logout-btn">Logout</a>
</nav>




<div class="form-container">
    <h2><%= editMode ? "Edit Borrow Record" : "Add Borrow Record" %></h2>

    <% if (error != null) { %>
        <div class="error">Error: <%= error %></div>
    <% } %>

    <form action="<%= editMode ? "UpdateBorrowDetailsServlet" : "AddRecordServlet" %>" method="post">
        <% if (editMode) { %>
            <input type="hidden" name="recordId" value="<%= record.getRecordId() %>">
        <% } %>

        <label>ISBN:</label>
        <input type="text" name="isbn" value="<%= isbn %>" <%= editMode ? "readonly" : "" %> required>

        <label>Book Title:</label>
        <input type="text" name="book_title" value="<%= bookTitle %>" readonly>

        <% if (!editMode) { %>
            <button type="submit" formaction="addRecords.jsp" formmethod="get">Check Book Title</button>
        <% } %>

        <label>Borrower Name:</label>
        <input type="text" name="borrower_name" value="<%= editMode ? record.getBorrowerName() : borrowerName %>" required>

        <label>Borrower Contact:</label>
        <input type="text" name="borrower_contact" value="<%= editMode ? record.getBorrowerContact() : borrowerContact %>" required>

        <label>Borrow Date:</label>
        <input type="date" name="borrow_date" value="<%= editMode ? sdf.format(record.getBorrowDate()) : borrowDateStr %>" required>

        <button type="submit"><%= editMode ? "Update" : "Add" %></button>
    </form>
</div>

</body>
</html>
