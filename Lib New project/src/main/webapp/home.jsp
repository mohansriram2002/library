<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    
    String userFullName = (String) session.getAttribute("userFullName");
    String userImage = (String) session.getAttribute("userImage");

    if (userFullName == null) {
        userFullName = "Guest";
    }
    if (userImage == null) {
        userImage = "uploads/default.png"; 
    }
%>
<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Library Home</title>
    <link rel="stylesheet" href="css/home.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">

    <style>
        /* White Navbar CSS */
        .navbar {
            position: fixed;
            top: 0;
            left: 0;
            width: 100%;
            display: flex;
            justify-content: space-between;
            align-items: center;
            background-color: white; /* White navbar */
            padding: 10px 30px;
            box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
            z-index: 1000;
        }

        .home-link i {
            font-size: 24px;
            color: #4CAF50;
        }

        .navbar-right {
            display: flex;
            align-items: center;
        }

        .user-card {
            display: flex;
            align-items: center;
            padding: 5px 10px;
           
            border-radius: 8px;
            background-color: white;
        }

        .profile-img {
            width: 40px;
            height: 40px;
            border-radius: 50%;
            object-fit: cover;
            margin-right: 10px;
        }

        .user-name {
            font-weight: bold;
            color: #333;
            margin-right: 10px;
        }

        .logout-btn {
            text-decoration: none;
            padding: 5px 10px;
            background-color: #f44336;
            color: white;
            border-radius: 5px;
            transition: background-color 0.3s ease;
        }

        .logout-btn:hover {
            background-color: #d32f2f;
        }

        
    </style>
</head>

<body>

    <nav class="navbar">
        <a href="home.jsp" class="home-link"><i class="fa fa-home"></i></a>
        <div class="navbar-right">
            <div class="user-card">
                <img src="<%= userImage %>" alt="Profile Image" class="profile-img">
                <span class="user-name"><%= userFullName %></span>
                <a href="LoginLibraryUser.jsp" class="logout-btn">Logout</a>
            </div>
        </div>
    </nav>

    <div class="content">
        <h1>Welcome to the Library</h1>
        <p>Manage your library books easily.</p>

        <div class="button-group">
            <a href="LoadBookFormServlet" class="btn add-btn">Add Book</a>
            <a href="viewBooks" class="btn">View Books</a>
           <a href="addRecords.jsp" class="btn edit-btn">Add Records</a>


            <a href="ViewRecordServlet" class="btn borrow-btn">View Records</a>
        </div>
    </div>

</body>

</html>
