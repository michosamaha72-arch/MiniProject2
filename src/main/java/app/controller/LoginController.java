package app.controller;

import app.MainApp;
import app.model.AccountsStore;
import app.model.UserAccount;
import java.io.IOException;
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

    private final AccountsStore accountsStore = AccountsStore.getInstance();

    @FXML
    private void handleLogin() throws IOException {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        UserAccount account = accountsStore.authenticate(username, password);
        if (account != null) {
            MainApp.setCurrentUser(account);
            errorLabel.setText("");
            MainApp.showHomeView();
            return;
        }
        errorLabel.setText("Invalid username or password.");
    }
}