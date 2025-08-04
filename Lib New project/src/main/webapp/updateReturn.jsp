<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ page import="model.AddRecords" %>
<%@ page import="java.text.SimpleDateFormat" %>

<%
    AddRecords record = (AddRecords) request.getAttribute("record");
    if (record == null) {
%>
    <h2 style="color: red; text-align: center;">Record not found. Please go back.</h2>
    <a href="ViewRecordServlet" style="text-align: center; display: block;">Back to List</a>
<%
        return;
    }

    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    String dueDateStr = (record.getDueDate() != null) ? sdf.format(record.getDueDate()) : "";
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Update Return Info</title>
   <link rel="stylesheet" href="css/updateReturn.css">
</head>
<body>
<div class="form-container">
    <h2>Update Return Information</h2>
    <form action="UpdateReturnDateServlet" method="post">
        <input type="hidden" name="recordId" value="<%= record.getRecordId() %>">
        <input type="hidden" name="dueDate" value="<%= dueDateStr %>">

        <label>ISBN:</label>
        <input type="text" value="<%= record.getIsbn() %>" readonly>

        <label>Borrower Name:</label>
        <input type="text" value="<%= record.getBorrowerName() %>" readonly>

        <label>Borrower Contact:</label>
        <input type="text" value="<%= record.getBorrowerContact() %>" readonly>

        <label>Borrow Date:</label>
        <input type="text" value="<%= sdf.format(record.getBorrowDate()) %>" readonly>

        <label>Due Date:</label>
        <input type="text" value="<%= dueDateStr %>" readonly>

        <label>Return Date:</label>
        <input type="date" name="returnDate" required>

        <button type="submit" class="btn">Update</button>
    </form>
</div>
</body>
</html>
