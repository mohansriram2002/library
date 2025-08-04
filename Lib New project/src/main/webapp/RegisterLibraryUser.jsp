<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Library User Registration</title>
    <link rel="stylesheet" href="css/register.css" />

    <style>
        .error {
            color: red;
            font-size: 14px;
            margin-top: 4px;
            display: block;
        }

        .notification {
            font-size: 15px;
            font-weight: bold;
            margin-bottom: 15px;
        }

        .notification.success {
            color: green;
        }

        .notification.error {
            color: red;
        }
    </style>
</head>

<body>
    <div class="form_container">
        <form action="RegisterLibraryUserServlet" method="post" enctype="multipart/form-data">
            <h1>User Registration</h1>

            <%
                String errorMsg = (String) request.getAttribute("errorMessage");
                String successMsg = (String) request.getAttribute("successMessage");

                String fullnameVal = (String) request.getAttribute("fullname");
                String emailVal = (String) request.getAttribute("email");
                String phoneVal = (String) request.getAttribute("phone");
                String usernameVal = (String) request.getAttribute("username");

                String fullnameError = (String) request.getAttribute("fullnameError");
                String emailError = (String) request.getAttribute("emailError");
                String phoneError = (String) request.getAttribute("phoneError");
                String usernameError = (String) request.getAttribute("usernameError");
                String imageError = (String) request.getAttribute("imageError");
                String passwordError = (String) request.getAttribute("passwordError");
            %>

            <% if (errorMsg != null) { %>
                <div class="notification error"><%= errorMsg %></div>
            <% } else if (successMsg != null) { %>
                <div class="notification success"><%= successMsg %></div>
            <% } %>

            <div class="form-group">
                <label for="fullname">Full Name</label>
                <input type="text" id="fullname" name="fullname" value="<%= fullnameVal != null ? fullnameVal : "" %>" required />
                <% if (fullnameError != null) { %>
                    <span class="error"><%= fullnameError %></span>
                <% } %>
            </div>

            <div class="form-group">
                <label for="email">Email ID</label>
                <input type="email" id="email" name="email" value="<%= emailVal != null ? emailVal : "" %>" required />
                <% if (emailError != null) { %>
                    <span class="error"><%= emailError %></span>
                <% } %>
            </div>

            <div class="form-group">
                <label for="phone">Phone Number</label>
                <input type="text" id="phone" name="phone" value="<%= phoneVal != null ? phoneVal : "" %>" required />
                <% if (phoneError != null) { %>
                    <span class="error"><%= phoneError %></span>
                <% } %>
            </div>

            <div class="form-group">
                <label for="username">Username</label>
                <input type="text" id="username" name="username" value="<%= usernameVal != null ? usernameVal : "" %>" required />
                <% if (usernameError != null) { %>
                    <span class="error"><%= usernameError %></span>
                <% } %>
            </div>

            <div class="form-group">
                <label for="image">Upload Image</label>
                <input type="file" id="image" name="image" accept="image/*" required />
                <% if (imageError != null) { %>
                    <span class="error"><%= imageError %></span>
                <% } %>
            </div>

            <div class="form-group">
                <label for="password">Password</label>
                <input type="password" id="password" name="password" required />
                <% if (passwordError != null) { %>
                    <span class="error"><%= passwordError %></span>
                <% } %>
            </div>

            <button type="submit">Register</button>

            <p class="redirect-text">Already registered? <a href="LoginLibraryUser.jsp">Login here</a></p>
        </form>
    </div>
</body>

</html>
