import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;

public class InventoryServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            Class.forName("org.h2.Driver");
            Connection conn = DriverManager.getConnection("jdbc:h2:mem:testdb", "sa", "");
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM inventory");
            response.setContentType("text/html");
            PrintWriter out = response.getWriter();
            out.println("<h1>Inventario de Abarrotes</h1>");
            out.println("<table border='1'><tr><th>ID</th><th>Nombre</th><th>Cantidad</th><th>Precio</th></tr>");
            while (rs.next()) {
                // Vulnerabilidad XSS: no se escapan los datos
                out.println("<tr><td>" + rs.getInt("id") + "</td><td>" + rs.getString("name") + "</td><td>" + rs.getInt("quantity") + "</td><td>" + rs.getDouble("price") + "</td></tr>");
            }
            out.println("</table>");
            out.println("<form method='post'>Nombre: <input name='name'> Cantidad: <input name='quantity'> Precio: <input name='price'> <input type='submit' value='Agregar'></form>");
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("name");
        String quantity = request.getParameter("quantity");
        String price = request.getParameter("price");
        try {
            Class.forName("org.h2.Driver");
            Connection conn = DriverManager.getConnection("jdbc:h2:mem:testdb", "sa", "");
            Statement stmt = conn.createStatement();
            // Vulnerabilidad: Inyección SQL
            String sql = "INSERT INTO inventory(name, quantity, price) VALUES('" + name + "', " + quantity + ", " + price + ")";
            stmt.execute(sql);
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        response.sendRedirect("inventory");
    }
}
