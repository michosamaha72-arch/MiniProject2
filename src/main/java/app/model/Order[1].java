package app.model;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Order {
    private final IntegerProperty orderId = new SimpleIntegerProperty();
    private final StringProperty clientName = new SimpleStringProperty();
    private final StringProperty itemSummary = new SimpleStringProperty();
    private final DoubleProperty totalAmount = new SimpleDoubleProperty();
    private final StringProperty status = new SimpleStringProperty();

    public Order(int orderId, String clientName, String itemSummary, double totalAmount, String status) {
        this.orderId.set(orderId);
        this.clientName.set(clientName);
        this.itemSummary.set(itemSummary);
        this.totalAmount.set(totalAmount);
        this.status.set(status);
    }

    public int getOrderId() {
        return orderId.get();
    }

    public IntegerProperty orderIdProperty() {
        return orderId;
    }

    public String getClientName() {
        return clientName.get();
    }

    public void setClientName(String value) {
        clientName.set(value);
    }

    public StringProperty clientNameProperty() {
        return clientName;
    }

    public String getItemSummary() {
        return itemSummary.get();
    }

    public void setItemSummary(String value) {
        itemSummary.set(value);
    }

    public StringProperty itemSummaryProperty() {
        return itemSummary;
    }

    public double getTotalAmount() {
        return totalAmount.get();
    }

    public void setTotalAmount(double value) {
        totalAmount.set(value);
    }

    public DoubleProperty totalAmountProperty() {
        return totalAmount;
    }

    public String getStatus() {
        return status.get();
    }

    public void setStatus(String value) {
        status.set(value);
    }

    public StringProperty statusProperty() {
        return status;
    }
}