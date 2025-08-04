package MainPage;

import java.io.File;
import java.io.IOException;
import java.sql.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.library.util.DBConnection;

@WebServlet("/RegisterLibraryUserServlet")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 2,   
    maxFileSize = 1024 * 1024 * 10,        
    maxRequestSize = 1024 * 1024 * 50      
)
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String UPLOAD_DIR = "uploads";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String fullname = request.getParameter("fullname");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        Part filePart = request.getPart("image");

        request.setAttribute("fullname", fullname);
        request.setAttribute("email", email);
        request.setAttribute("phone", phone);
        request.setAttribute("username", username);

        boolean hasError = false;
        if (isEmpty(fullname)) {
            request.setAttribute("fullnameError", "Full name is required.");
            hasError = true;
        }
        if (isEmpty(email)) {
            request.setAttribute("emailError", "Email is required.");
            hasError = true;
        }
        if (isEmpty(phone)) {
            request.setAttribute("phoneError", "Phone number is required.");
            hasError = true;
        }
        if (isEmpty(username)) {
            request.setAttribute("usernameError", "Username is required.");
            hasError = true;
        }
        if (filePart == null || filePart.getSize() == 0) {
            request.setAttribute("imageError", "Please upload an image.");
            hasError = true;
        }
        if (isEmpty(password)) {
            request.setAttribute("passwordError", "Password is required.");
            hasError = true;
        }

        if (hasError) {
            request.setAttribute("errorMessage", "Please correct the highlighted errors.");
            request.getRequestDispatcher("RegisterLibraryUser.jsp").forward(request, response);
            return;
        }

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                request.setAttribute("errorMessage", "Database connection failed.");
                request.getRequestDispatcher("RegisterLibraryUser.jsp").forward(request, response);
                return;
            }

            String checkSql = "SELECT 1 FROM library_users WHERE email = ? OR username = ?";
            try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
                checkStmt.setString(1, email);
                checkStmt.setString(2, username);
                ResultSet rs = checkStmt.executeQuery();
                if (rs.next()) {
                    request.setAttribute("errorMessage", "Email or Username is already registered.");
                    request.getRequestDispatcher("RegisterLibraryUser.jsp").forward(request, response);
                    return;
                }
            }

            String fileName = extractFileName(filePart);
            String uploadPath = getServletContext().getRealPath("") + File.separator + UPLOAD_DIR;
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) uploadDir.mkdirs();
            String filePath = uploadPath + File.separator + fileName;
            filePart.write(filePath);

            String insertSql = "INSERT INTO library_users (fullname, email, phone, username, password, image) VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
                ps.setString(1, fullname);
                ps.setString(2, email);
                ps.setString(3, phone);
                ps.setString(4, username);
                ps.setString(5, password);
                ps.setString(6, fileName);

                int result = ps.executeUpdate();
                if (result > 0) {
                    request.setAttribute("successMessage", "Registration successful!");
                    request.setAttribute("fullname", null);
                    request.setAttribute("email", null);
                    request.setAttribute("phone", null);
                    request.setAttribute("username", null);
                } else {
                    request.setAttribute("errorMessage", "Registration failed. Please try again.");
                }
            }

            request.getRequestDispatcher("RegisterLibraryUser.jsp").forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Database error: " + e.getMessage());
            request.getRequestDispatcher("RegisterLibraryUser.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Unexpected error: " + e.getMessage());
            request.getRequestDispatcher("RegisterLibraryUser.jsp").forward(request, response);
        }
    }

    private boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    private String extractFileName(Part part) {
        if (part == null) return null;
        String contentDisp = part.getHeader("content-disposition");
        for (String token : contentDisp.split(";")) {
            if (token.trim().startsWith("filename")) {
                return new File(token.substring(token.indexOf('=') + 1).replace("\"", "")).getName();
            }
        }
        return null;
    }
}
