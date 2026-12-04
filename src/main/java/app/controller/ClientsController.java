package app.controller;

import app.MainApp;
import app.model.Client;
import app.model.ClientsStore;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class ClientsController {
    @FXML
    private TextField nameField;

    @FXML
    private TextField emailField;

    @FXML
    private TextField phoneField;

    @FXML
    private TextField cityField;

    @FXML
    private Label statusLabel;

    @FXML
    private TableView<Client> clientsTable;

    @FXML
    private TableColumn<Client, Number> idCol;

    @FXML
    private TableColumn<Client, String> nameCol;

    @FXML
    private TableColumn<Client, String> emailCol;

    @FXML
    private TableColumn<Client, String> phoneCol;

    @FXML
    private TableColumn<Client, String> cityCol;

    private final ClientsStore store = ClientsStore.getInstance();

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(data -> data.getValue().idProperty());
        nameCol.setCellValueFactory(data -> data.getValue().fullNameProperty());
        emailCol.setCellValueFactory(data -> data.getValue().emailProperty());
        phoneCol.setCellValueFactory(data -> data.getValue().phoneProperty());
        cityCol.setCellValueFactory(data -> data.getValue().cityProperty());

        clientsTable.setItems(store.getClients());
        clientsTable.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, selected) -> {
            if (selected != null) {
                nameField.setText(selected.getFullName());
                emailField.setText(selected.getEmail());
                phoneField.setText(selected.getPhone());
                cityField.setText(selected.getCity());
            }
        });
    }

    @FXML
    private void handleCreate() {
        if (nameField.getText().isBlank() || emailField.getText().isBlank()) {
            statusLabel.setText("Name and email are required.");
            return;
        }
        store.addClient(
                nameField.getText().trim(),
                emailField.getText().trim(),
                phoneField.getText().trim(),
                cityField.getText().trim()
        );
        statusLabel.setText("Client added.");
        clearForm();
    }

    @FXML
    private void handleUpdate() {
        Client selected = clientsTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            statusLabel.setText("Select a client to update.");
            return;
        }
        store.updateClient(
                selected,
                nameField.getText().trim(),
                emailField.getText().trim(),
                phoneField.getText().trim(),
                cityField.getText().trim()
        );
        clientsTable.refresh();
        statusLabel.setText("Client updated.");
    }

    @FXML
    private void handleDelete() {
        Client selected = clientsTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            statusLabel.setText("Select a client to delete.");
            return;
        }
        store.deleteClient(selected);
        statusLabel.setText("Client deleted.");
        clearForm();
    }

    @FXML
    private void clearForm() {
        nameField.clear();
        emailField.clear();
        phoneField.clear();
        cityField.clear();
        clientsTable.getSelectionModel().clearSelection();
    }

    @FXML
    private void handleBack() throws IOException {
        MainApp.showHomeView();
    }
}