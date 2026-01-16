package Message;

import DB.DBCon;
import java.io.IOException;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class feedback extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("Name");
        String email = request.getParameter("Email");
        String feedbackType = request.getParameter("Feedback");
        String message = request.getParameter("Message");
        try {
            DBCon db = new DBCon();
            String sql =
              "INSERT INTO feedback(name, email, feedback_type, message) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = db.con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, feedbackType);
            ps.setString(4, message);
            ps.executeUpdate();
            response.sendRedirect("index.html?msg=success");
        } catch (Exception e) {
            response.getWriter().println("Error: " + e);
        }
    }
}