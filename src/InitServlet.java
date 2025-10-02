import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;

public class InitServlet extends HttpServlet {
    public void init() {
        try {
            Class.forName("org.h2.Driver");
            Connection conn = DriverManager.getConnection("jdbc:h2:mem:testdb", "sa", "");
            Statement stmt = conn.createStatement();
            stmt.execute("CREATE TABLE IF NOT EXISTS users(username VARCHAR(255), password VARCHAR(255))");
            stmt.execute("INSERT INTO users VALUES('admin', 'admin123')");
            stmt.execute("CREATE TABLE IF NOT EXISTS inventory(id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(255), quantity INT, price DOUBLE)");
            stmt.execute("INSERT INTO inventory(name, quantity, price) VALUES('Arroz', 10, 20.5), ('Frijol', 15, 18.0)");
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
