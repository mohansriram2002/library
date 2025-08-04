package MainPage;

import java.io.IOException;
import java.sql.*;

import com.library.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/LoginLibraryUserServlet")
public class LoginLibraryUserServlet extends HttpServlet {
	 private static final long serialVersionUID = 1L;
    

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        request.setAttribute("usernameValue", username); 
        
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM library_users WHERE username = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (!rs.next()) {
                request.setAttribute("usernameError", "This username is not registered.");
                request.getRequestDispatcher("LoginLibraryUser.jsp").forward(request, response);
                return;
            }

            String correctPassword = rs.getString("password");

            if (!password.equals(correctPassword)) {
                request.setAttribute("passwordError", "Incorrect password.");
                request.getRequestDispatcher("LoginLibraryUser.jsp").forward(request, response);
                return;
            }

            String fullName = rs.getString("fullname");
            String imageFile = rs.getString("image");

            HttpSession session = request.getSession();
            session.setAttribute("userFullName", fullName);
            session.setAttribute("userImage", "uploads/" + imageFile);

            response.sendRedirect("home.jsp");

        } catch (Exception e) {
            request.setAttribute("usernameError", "Server error. Please try again.");
            request.getRequestDispatcher("LoginLibraryUser.jsp").forward(request, response);
        }
    }
}
