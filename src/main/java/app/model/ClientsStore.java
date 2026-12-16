package app.model;

import app.db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ClientsStore {
    private static final ClientsStore INSTANCE = new ClientsStore();
    private final ObservableList<Client> clients = FXCollections.observableArrayList();

    private ClientsStore() {
        loadClients();
    }

    public static ClientsStore getInstance() {
        return INSTANCE;
    }

    public ObservableList<Client> getClients() {
        return clients;
    }

    public void loadClients() {
        clients.clear();
        String sql = "SELECT id, full_name, email, phone, city FROM Clients ORDER BY id";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                clients.add(new Client(
                    rs.getInt("id"),
                    rs.getString("full_name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("city")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addClient(String fullName, String email, String phone, String city) {
        String sql = "INSERT INTO Clients (full_name, email, phone, city) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, fullName);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.setString(4, city);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    clients.add(new Client(keys.getInt(1), fullName, email, phone, city));
                } else {
                    loadClients();
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateClient(Client client, String fullName, String email, String phone, String city) {
        if (client == null) {
            return;
        }
        String sql = "UPDATE Clients SET full_name = ?, email = ?, phone = ?, city = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, fullName);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.setString(4, city);
            ps.setInt(5, client.getId());
            ps.executeUpdate();

            client.setFullName(fullName);
            client.setEmail(email);
            client.setPhone(phone);
            client.setCity(city);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteClient(Client client) {
        if (client == null) {
            return;
        }
        String sql = "DELETE FROM Clients WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, client.getId());
            ps.executeUpdate();
            clients.remove(client);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}