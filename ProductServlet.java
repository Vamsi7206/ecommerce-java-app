import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class ProductServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String jdbcURL = "jdbc:mysql://localhost:3306/ecommerce";
        String dbUser = "root";
        String dbPass = "";

        res.setContentType("application/json");
        PrintWriter out = res.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(jdbcURL, dbUser, dbPass);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM products");

            out.print("[");
            boolean first = true;
            while (rs.next()) {
                if (!first) out.print(",");
                out.print("{\"id\":" + rs.getInt("id") + ",\"name\":\"" + rs.getString("name") + "\",\"price\":" + rs.getDouble("price) + "}");
                first = false;
            }
            out.print("]");
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
            out.print("[]");
        }
    }
}
