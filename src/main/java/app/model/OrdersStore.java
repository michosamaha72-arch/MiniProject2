package app.model;

import app.db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class OrdersStore {
    private static final OrdersStore INSTANCE = new OrdersStore();
    private final ObservableList<Order> orders = FXCollections.observableArrayList();

    private OrdersStore() {
        loadOrders();
    }

    public static OrdersStore getInstance() {
        return INSTANCE;
    }

    public ObservableList<Order> getOrders() {
        return orders;
    }

    public void loadOrders() {
        orders.clear();
        String sql = "SELECT order_id, client_name, item_summary, total_amount, status FROM Orders ORDER BY order_id";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                orders.add(new Order(
                    rs.getInt("order_id"),
                    rs.getString("client_name"),
                    rs.getString("item_summary"),
                    rs.getDouble("total_amount"),
                    rs.getString("status")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addOrder(String clientName, String itemSummary, double totalAmount, String status) {
        String sql = "INSERT INTO Orders (client_name, item_summary, total_amount, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, clientName);
            ps.setString(2, itemSummary);
            ps.setDouble(3, totalAmount);
            ps.setString(4, status);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    orders.add(new Order(keys.getInt(1), clientName, itemSummary, totalAmount, status));
                } else {
                    loadOrders();
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateOrder(Order order, String clientName, String itemSummary, double totalAmount, String status) {
        if (order == null) {
            return;
        }
        String sql = "UPDATE Orders SET client_name = ?, item_summary = ?, total_amount = ?, status = ? WHERE order_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, clientName);
            ps.setString(2, itemSummary);
            ps.setDouble(3, totalAmount);
            ps.setString(4, status);
            ps.setInt(5, order.getOrderId());
            ps.executeUpdate();

            order.setClientName(clientName);
            order.setItemSummary(itemSummary);
            order.setTotalAmount(totalAmount);
            order.setStatus(status);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteOrder(Order order) {
        if (order == null) {
            return;
        }
        String sql = "DELETE FROM Orders WHERE order_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, order.getOrderId());
            ps.executeUpdate();
            orders.remove(order);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}