<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Library User Login</title>
    <link rel="stylesheet" href="css/login.css" />
    <style>
    .error {
        color: red;
        font-size: 13px;
        margin-top: 5px;
        display: block;
    }
</style>
    
</head>

<body>
    <div class="login-box">
        <h2>Library User Login</h2>

        <form action="LoginLibraryUserServlet" method="post">
            <%
                String usernameError = (String) request.getAttribute("usernameError");
                String passwordError = (String) request.getAttribute("passwordError");
                String usernameValue = (String) request.getAttribute("usernameValue");
            %>

    
            <div>
                <label for="username">Username:</label>
                <input type="text" id="username" name="username" placeholder="Enter Username" 
                       value="<%= usernameValue != null ? usernameValue : "" %>" required />
                <% if (usernameError != null) { %>
                    <span class="error"><%= usernameError %></span>
                <% } %>
            </div>

      
            <div>
                <label for="password">Password:</label>
                <input type="password" id="password" name="password" placeholder="Enter Password" required />
                <% if (passwordError != null) { %>
                    <span class="error"><%= passwordError %></span>
                <% } %>
            </div>

           
            <div>
                <button type="submit" class="submit-button">Login</button>
            </div>
        </form>

 
        <p>If you don't have an account, click <a href="RegisterLibraryUser.jsp"><u>Register</u></a></p>
    </div>
</body>

</html>
