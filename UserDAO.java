import java.sql.*;

public class UserDAO {

    /**
     * Returns the role ("admin" or "customer") if username+password match,
     * otherwise null.
     * NOTE: passwords here are stored in plain text as your DB has them — for
     * production use hashing.
     */
    public String login(String username, String password) {
        String sql = "SELECT role FROM `user` WHERE username = ? AND password = ?";
        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("role");
                }
            }
        } catch (SQLException e) {
            System.err.println("Login error: " + e.getMessage());
        }
        return null;
    }
}
