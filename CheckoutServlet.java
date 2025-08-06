import java.io.*;
import java.sql.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class CheckoutServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        HttpSession session = req.getSession();
        ArrayList<Integer> cart = (ArrayList<Integer>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) return;

        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/ecommerce", "root", "");

            double total = 0;
            for (int id : cart) {
                PreparedStatement ps = conn.prepareStatement("SELECT price FROM products WHERE id=?");
                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) total += rs.getDouble("price");
            }

            PreparedStatement orderStmt = conn.prepareStatement("INSERT INTO orders(user_id, total) VALUES (?, ?)");
            orderStmt.setInt(1, 1); // hardcoded user ID
            orderStmt.setDouble(2, total);
            orderStmt.executeUpdate();

            session.removeAttribute("cart"); // clear cart
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
