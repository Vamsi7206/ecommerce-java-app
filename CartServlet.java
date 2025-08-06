import java.io.*;
import java.sql.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class CartServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        HttpSession session = req.getSession();
        ArrayList<Integer> cart = (ArrayList<Integer>) session.getAttribute("cart");
        if (cart == null) cart = new ArrayList<>();

        res.setContentType("application/json");
        PrintWriter out = res.getWriter();

        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/ecommerce", "root", "");
            String inClause = String.join(",", Collections.nCopies(cart.size(), "?"));
            if (cart.isEmpty()) {
                out.print("[]");
                return;
            }

            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM products WHERE id IN (" + inClause + ")");
            for (int i = 0; i < cart.size(); i++) {
                stmt.setInt(i + 1, cart.get(i));
            }

            ResultSet rs = stmt.executeQuery();
            out.print("[");
            boolean first = true;
            while (rs.next()) {
                if (!first) out.print(",");
                out.print("{\"name\":\"" + rs.getString("name") + "\",\"price\":" + rs.getDouble("price") + "}");
                first = false;
            }
            out.print("]");
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
            out.print("[]");
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        int productId = Integer.parseInt(req.getParameter("productId"));
        HttpSession session = req.getSession();
        ArrayList<Integer> cart = (ArrayList<Integer>) session.getAttribute("cart");
        if (cart == null) cart = new ArrayList<>();
        cart.add(productId);
        session.setAttribute("cart", cart);
    }
}
