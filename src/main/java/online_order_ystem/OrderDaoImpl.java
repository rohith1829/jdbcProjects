package online_order_ystem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDaoImpl implements OrderDao {

    private static final String URL = "jdbc:mysql://localhost:3306/online_order_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "1829";

    private Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    @Override
    public boolean insertOrder(Order order) {
        String sql = "INSERT INTO Orders(order_id, cust_id, order_date, amount) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, order.getOrderId());
            ps.setInt(2, order.getCustId());
            ps.setDate(3, new java.sql.Date(order.getOrderDate().getTime()));
            ps.setDouble(4, order.getAmount());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Order> getOrdersByCustomer(int custId) {
        List<Order> list = new ArrayList<>();
        String sql = "SELECT * FROM Orders WHERE cust_id=?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, custId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Order(
                        rs.getInt("order_id"),
                        rs.getInt("cust_id"),
                        rs.getDate("order_date"),
                        rs.getDouble("amount")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<CustomerTotal> getTopCustomers(int topN) {
        List<CustomerTotal> list = new ArrayList<>();
        String sql = "SELECT c.cust_id, c.cust_name, SUM(o.amount) total " +
                     "FROM Customer c JOIN Orders o ON c.cust_id=o.cust_id " +
                     "GROUP BY c.cust_id, c.cust_name ORDER BY total DESC LIMIT ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, topN);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new CustomerTotal(
                        rs.getInt("cust_id"),
                        rs.getString("cust_name"),
                        rs.getDouble("total")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean placeOrderTransaction(Order order) {
        String insertOrder = "INSERT INTO Orders(order_id, cust_id, order_date, amount) VALUES (?, ?, ?, ?)";
        String updateCustomer = "UPDATE Customer SET last_order_date=? WHERE cust_id=?";
        try (Connection conn = getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps1 = conn.prepareStatement(insertOrder);
                 PreparedStatement ps2 = conn.prepareStatement(updateCustomer)) {

                ps1.setInt(1, order.getOrderId());
                ps1.setInt(2, order.getCustId());
                ps1.setDate(3, new java.sql.Date(order.getOrderDate().getTime()));
                ps1.setDouble(4, order.getAmount());
                ps1.executeUpdate();

                ps2.setDate(1, new java.sql.Date(order.getOrderDate().getTime()));
                ps2.setInt(2, order.getCustId());
                ps2.executeUpdate();

                conn.commit();
                return true;
            } catch (Exception e) {
                conn.rollback();
                e.printStackTrace();
            } finally {
                conn.setAutoCommit(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
