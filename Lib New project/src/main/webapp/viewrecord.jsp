<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="model.AddRecords" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Borrow Records - Library Management</title>
    <link rel="stylesheet" href="css/nav.css">
    <link rel="stylesheet" href="css/viewRecord.css">
    
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <style>
        .container {
            background-color: rgba(255, 255, 255, 0.3);
            backdrop-filter: blur(10px);
            width: 90%;
            margin: 120px auto 50px auto;
            padding: 20px;
            border-radius: 8px;
            box-sizing: border-box;
            box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
        }

        h2 {
            text-align: center;
            color: #333;
            margin-bottom: 30px;
        }

        .filter-section {
            display: flex;
            align-items: center;
            gap: 25px;
            background: #ffffff;
            padding: 20px;
            border-radius: 8px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
            margin-bottom: 30px;
            flex-wrap: wrap;
            justify-content: center;
        }

        .filter-section label {
            font-weight: bold;
            color: #333;
        }

        .filter-section input[type="date"] {
            padding: 6px 10px;
            border: 1px solid #ccc;
            border-radius: 4px;
            min-width: 140px;
        }

        .button-wrapper {
            display: flex;
            gap: 12px;
            align-items: center;
        }

        .btn {
            padding: 8px 14px;
            border: none;
            background-color: #007BFF;
            color: #fff;
            border-radius: 4px;
            cursor: pointer;
            text-decoration: none;
        }

        .btn:hover {
            background-color: #0056b3;
        }

        .btn-icon {
            color: #333;
            font-size: 16px;
        }

        .btn-icon:hover {
            color: #000;
        }
    </style>
</head>
<body>
    <nav class="navbar">
        <a href="home.jsp" class="home-link"><i class="fa fa-home"></i></a>
        <div class="logo">Library System</div>
        <a href="LoginLibraryUser.jsp" class="logout-btn">Logout</a>
    </nav>

    <div class="container">
        <h2>Borrow Records</h2>

        <!-- Filter Form -->
        <form method="get" action="ViewRecordServlet" class="filter-section">
            <div>
                <label>Borrow Date From:</label>
                <input type="date" name="borrowDateFrom" value="<%= request.getParameter("borrowDateFrom") != null ? request.getParameter("borrowDateFrom") : "" %>">
                <label>To:</label>
                <input type="date" name="borrowDateTo" value="<%= request.getParameter("borrowDateTo") != null ? request.getParameter("borrowDateTo") : "" %>">
            </div>
            <div>
                <label>Due Date From:</label>
                <input type="date" name="dueDateFrom" value="<%= request.getParameter("dueDateFrom") != null ? request.getParameter("dueDateFrom") : "" %>">
                <label>To:</label>
                <input type="date" name="dueDateTo" value="<%= request.getParameter("dueDateTo") != null ? request.getParameter("dueDateTo") : "" %>">
            </div>
            <div>
                <label>Return Date From:</label>
                <input type="date" name="returnDateFrom" value="<%= request.getParameter("returnDateFrom") != null ? request.getParameter("returnDateFrom") : "" %>">
                <label>To:</label>
                <input type="date" name="returnDateTo" value="<%= request.getParameter("returnDateTo") != null ? request.getParameter("returnDateTo") : "" %>">
            </div>
            <div class="button-wrapper">
                <button type="submit" class="btn">Apply Filters</button>
                <a href="ViewRecordServlet" class="btn">Reset</a>
            </div>
        </form>

        <!-- Table Section -->
        <div class="table-container">
            <table border="1" cellpadding="10" cellspacing="0">
                <thead>
                    <tr>
                        <th>Record ID</th>
                        <th>ISBN</th>
                        <th>Borrower Name</th>
                        <th>Borrower Contact</th>
                        <th>Borrow Date</th>
                        <th>Due Date</th>
                        <th>Return Date</th>
                        <th>Fine Amount</th>
                        <th>Status</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                <%
                    List<AddRecords> recordList = (List<AddRecords>) request.getAttribute("recordList");
                    if (recordList != null && !recordList.isEmpty()) {
                        for (AddRecords record : recordList) {
                %>
                    <tr>
                        <td><%= record.getRecordId() %></td>
                        <td><%= record.getIsbn() %></td>
                        <td><%= record.getBorrowerName() %></td>
                        <td><%= record.getBorrowerContact() %></td>
                        <td><%= record.getBorrowDate() %></td>
                        <td><%= record.getDueDate() %></td>
                        <td><%= record.getReturnDate() != null ? record.getReturnDate() : "--" %></td>
                        <td><%= record.getFineAmount() %></td>
                        <td><%= record.getStatus() %></td>
                        <td style="text-align: center;">
                            <div style="display: flex; flex-direction: column; gap: 8px;">
                                <a href="EditRecordServlet?recordId=<%= record.getRecordId() %>" class="btn-icon" title="Edit Record">
                                    <i class="fas fa-edit"></i>
                                </a>
                                <a href="EditReturnInfoServlet?recordId=<%= record.getRecordId() %>" class="btn-icon" title="Update Return">
                                    <i class="fas fa-rotate-right"></i>
                                </a>
                                <a href="DeleteRecordServlet?recordId=<%= record.getRecordId() %>" class="btn-icon" title="Delete"
                                    onclick="return confirm('Are you sure you want to delete this record?');">
                                    <i class="fas fa-trash-alt"></i>
                                </a>
                            </div>
                        </td>
                    </tr>
                <%
                        }
                    } else {
                %>
                    <tr>
                        <td colspan="10" style="text-align: center;">No Borrow Records Found</td>
                    </tr>
                <%
                    }
                %>
                </tbody>
            </table>
        </div>
    </div>
</body>
</html>
