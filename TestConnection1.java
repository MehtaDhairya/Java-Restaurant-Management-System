import java.sql.*;

public class TestConnection1 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/restaurant";
        String user = "root";
        String pass = "_.Dhairya._";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, pass);
            System.out.println("Database Connected Successfully!");
            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
