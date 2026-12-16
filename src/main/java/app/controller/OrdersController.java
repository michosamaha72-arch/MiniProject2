package app.controller;

import app.MainApp;
import app.model.Order;
import app.model.OrdersStore;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class OrdersController {
    @FXML
    private TableView<Order> ordersTable;

    @FXML
    private TableColumn<Order, Number> idColumn;

    @FXML
    private TableColumn<Order, String> clientColumn;

    @FXML
    private TableColumn<Order, String> itemsColumn;

    @FXML
    private TableColumn<Order, Number> amountColumn;

    @FXML
    private TableColumn<Order, String> statusColumn;

    @FXML
    private TextField clientNameField;

    @FXML
    private TextField itemSummaryField;

    @FXML
    private TextField totalAmountField;

    @FXML
    private TextField statusField;

    @FXML
    private Label messageLabel;

    private final OrdersStore ordersStore = OrdersStore.getInstance();

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(cell -> cell.getValue().orderIdProperty());
        clientColumn.setCellValueFactory(cell -> cell.getValue().clientNameProperty());
        itemsColumn.setCellValueFactory(cell -> cell.getValue().itemSummaryProperty());
        amountColumn.setCellValueFactory(cell -> cell.getValue().totalAmountProperty());
        statusColumn.setCellValueFactory(cell -> cell.getValue().statusProperty());

        ordersTable.setItems(ordersStore.getOrders());
        ordersTable.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, selected) -> {
            if (selected != null) {
                clientNameField.setText(selected.getClientName());
                itemSummaryField.setText(selected.getItemSummary());
                totalAmountField.setText(String.valueOf(selected.getTotalAmount()));
                statusField.setText(selected.getStatus());
            }
        });
    }

    @FXML
    private void handleAddOrder() {
        String clientName = clientNameField.getText().trim();
        String itemSummary = itemSummaryField.getText().trim();
        String status = statusField.getText().trim();
        double amount;
        try {
            amount = Double.parseDouble(totalAmountField.getText().trim());
        } catch (NumberFormatException e) {
            messageLabel.setText("Enter a valid number for total.");
            return;
        }
        if (clientName.isEmpty() || itemSummary.isEmpty() || status.isEmpty()) {
            messageLabel.setText("Fill in all fields.");
            return;
        }
        ordersStore.addOrder(clientName, itemSummary, amount, status);
        clearFields();
        messageLabel.setText("Order added.");
    }

    @FXML
    private void handleUpdateOrder() {
        Order selected = ordersTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            messageLabel.setText("Select an order first.");
            return;
        }
        String clientName = clientNameField.getText().trim();
        String itemSummary = itemSummaryField.getText().trim();
        String status = statusField.getText().trim();
        double amount;
        try {
            amount = Double.parseDouble(totalAmountField.getText().trim());
        } catch (NumberFormatException e) {
            messageLabel.setText("Enter a valid number for total.");
            return;
        }
        ordersStore.updateOrder(selected, clientName, itemSummary, amount, status);
        ordersTable.refresh();
        messageLabel.setText("Order updated.");
    }

    @FXML
    private void handleDeleteOrder() {
        Order selected = ordersTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            messageLabel.setText("Select an order first.");
            return;
        }
        ordersStore.deleteOrder(selected);
        clearFields();
        messageLabel.setText("Order deleted.");
    }

    @FXML
    private void handleBackHome() throws IOException {
        MainApp.showHomeView();
    }

    private void clearFields() {
        clientNameField.clear();
        itemSummaryField.clear();
        totalAmountField.clear();
        statusField.clear();
    }
}