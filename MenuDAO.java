import java.sql.*;

public class MenuDAO {

    public void displayMenu() {
        String sql = "SELECT id, item_name, price FROM menu";
        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            System.out.println("======= MENU =======");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("item_name");
                int price = rs.getInt("price");
                System.out.printf("%d. %s -- %drs%n", id, name, price);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching menu: " + e.getMessage());
        }
    }

    public void addItem(String itemName, int price) {
        String sql = "INSERT INTO menu(item_name, price) VALUES (?, ?)";
        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, itemName);
            ps.setInt(2, price);
            ps.executeUpdate();
            System.out.println("Item added!");
        } catch (SQLException e) {
            System.err.println("Error adding item: " + e.getMessage());
        }
    }

    public void removeItemById(int id) {
        String sql = "DELETE FROM menu WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Item removed!");
            else
                System.out.println("No item found with id " + id);
        } catch (SQLException e) {
            System.err.println("Error removing item: " + e.getMessage());
        }
    }

    public void updateItem(int id, String newName, int newPrice) {
        String sql = "UPDATE menu SET item_name = ?, price = ? WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, newName);
            ps.setInt(2, newPrice);
            ps.setInt(3, id);
            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Item updated!");
            else
                System.out.println("No item found with id " + id);
        } catch (SQLException e) {
            System.err.println("Error updating item: " + e.getMessage());
        }
    }

    public boolean exists(int id) {
        String sql = "SELECT 1 FROM menu WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            return false;
        }
    }
}
