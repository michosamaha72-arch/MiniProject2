package app.controller;

import app.MainApp;
import app.model.UserAccount;
import java.io.IOException;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label errorLabel;

    private final List<UserAccount> accounts = List.of(
            new UserAccount("member1", "pass123", "Clients Owner"),
            new UserAccount("member2", "pass456", "Orders Owner")
    );

    @FXML
    private void handleLogin() throws IOException {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        for (UserAccount account : accounts) {
            if (account.getUsername().equals(username) && account.getPassword().equals(password)) {
                MainApp.setCurrentUser(account);
                errorLabel.setText("");
                MainApp.showHomeView();
                return;
            }
        }
        errorLabel.setText("Invalid username or password.");
    }
}