import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String user = request.getParameter("username");
        String pass = request.getParameter("password");
        try {
            Class.forName("org.h2.Driver");
            Connection conn = DriverManager.getConnection("jdbc:h2:mem:testdb", "sa", "");
            Statement stmt = conn.createStatement();
            // Vulnerabilidad: Inyección SQL
            String sql = "SELECT * FROM users WHERE username='" + user + "' AND password='" + pass + "'";
            ResultSet rs = stmt.executeQuery(sql);
            response.setContentType("text/html");
            PrintWriter out = response.getWriter();
            if (rs.next()) {
                out.println("<h1>Bienvenido, " + user + "!</h1>");
                out.println("<a href='inventory'>Ir al inventario</a>");
            } else {
                out.println("<h1>Login fallido</h1>");
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
