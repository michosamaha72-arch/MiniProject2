package app.controller;

import app.MainApp;
import app.model.UserAccount;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HomeController {
    @FXML
    private Label welcomeLabel;

    public void setAuthenticatedUser(UserAccount user) {
        welcomeLabel.setText("Welcome, " + user.getUsername() + " (" + user.getRole() + ")");
    }

    @FXML
    private void openClientsView() throws IOException {
        MainApp.showClientsView();
    }

    @FXML
    private void openOrdersView() throws IOException {
        MainApp.showOrdersView();
    }

    @FXML
    private void handleLogout() throws IOException {
        MainApp.setCurrentUser(null);
        MainApp.showLoginView();
    }
}
