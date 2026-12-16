package app.model;

import app.db.DBConnection;
import app.util.PasswordUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountsStore {
    private static final AccountsStore INSTANCE = new AccountsStore();

    private AccountsStore() {
        seedDefaultAccountsIfEmpty();
    }

    public static AccountsStore getInstance() {
        return INSTANCE;
    }

    private void seedDefaultAccountsIfEmpty() {
        String countSql = "SELECT COUNT(*) FROM Accounts";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(countSql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next() && rs.getInt(1) == 0) {
                registerAccount("member1", "pass123", "Clients Owner");
                registerAccount("member2", "pass456", "Orders Owner");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void registerAccount(String username, String plainPassword, String role) {
        String sql = "INSERT INTO Accounts (username, password_hash, role) VALUES (?, ?, ?)";
        String hashed = PasswordUtil.hashPassword(plainPassword);
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, hashed);
            ps.setString(3, role);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public UserAccount authenticate(String username, String plainPassword) {
        String sql = "SELECT username, password_hash, role FROM Accounts WHERE username = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String storedHash = rs.getString("password_hash");
                    if (PasswordUtil.verifyPassword(plainPassword, storedHash)) {
                        return new UserAccount(
                            rs.getString("username"),
                            "",
                            rs.getString("role")
                        );
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}