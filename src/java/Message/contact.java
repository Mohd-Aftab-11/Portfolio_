package Message;

import DB.DBCon;
import java.io.IOException;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class contact extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String Name = request.getParameter("Name");
        String Email = request.getParameter("Email");
        String Message = request.getParameter("Message");
        try {
            DBCon db = new DBCon();
            String sql = "INSERT INTO contact_us(name, email, message) VALUES (?,?,?)";
            PreparedStatement ps = db.con.prepareStatement(sql);
            ps.setString(1, Name);
            ps.setString(2, Email);
            ps.setString(3, Message);
            ps.executeUpdate();
            response.sendRedirect("index.html?msg=success");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("index.html?msg=error");
        }
    }
}