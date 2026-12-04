package app;

import app.controller.HomeController;
import app.model.UserAccount;
import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {
    private static Stage primaryStage;
    private static UserAccount currentUser;

    @Override
    public void start(Stage stage) throws IOException {
        primaryStage = stage;
        primaryStage.setTitle("Mini Project 3 - MVC CRUD");
        showLoginView();
        primaryStage.show();
    }

    public static void setCurrentUser(UserAccount user) {
        currentUser = user;
    }

    public static UserAccount getCurrentUser() {
        return currentUser;
    }

    public static void showLoginView() throws IOException {
        setScene("/app/view/LoginView.fxml", 420, 300);
    }

    public static void showHomeView() throws IOException {
        FXMLLoader loader = new FXMLLoader(MainApp.class.getResource("/app/view/HomeView.fxml"));
        Parent root = loader.load();
        HomeController controller = loader.getController();
        if (currentUser != null) {
            controller.setAuthenticatedUser(currentUser);
        }
        primaryStage.setScene(new Scene(root, 520, 280));
    }

    public static void showClientsView() throws IOException {
        setScene("/app/view/ClientsView.fxml", 760, 500);
    }

    public static void showOrdersView() throws IOException {
        setScene("/app/view/OrdersView.fxml", 760, 500);
    }

    private static void setScene(String fxmlPath, double width, double height) throws IOException {
        FXMLLoader loader = new FXMLLoader(MainApp.class.getResource(fxmlPath));
        Parent root = loader.load();
        primaryStage.setScene(new Scene(root, width, height));
    }

    public static void main(String[] args) {
        launch(args);
    }
}