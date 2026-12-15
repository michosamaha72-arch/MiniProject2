package app.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class OrdersStore {
    private static final OrdersStore INSTANCE = new OrdersStore();
    private final ObservableList<Order> orders = FXCollections.observableArrayList();
    private int nextId = 1;

    private OrdersStore() {
        addOrder("Sample Client", "Starter Package", 120.0, "Pending");
    }

    public static OrdersStore getInstance() {
        return INSTANCE;
    }

    public ObservableList<Order> getOrders() {
        return orders;
    }

    public void addOrder(String clientName, String itemSummary, double totalAmount, String status) {
        orders.add(new Order(nextId++, clientName, itemSummary, totalAmount, status));
    }

    public void updateOrder(Order order, String clientName, String itemSummary, double totalAmount, String status) {
        if (order == null) {
            return;
        }
        order.setClientName(clientName);
        order.setItemSummary(itemSummary);
        order.setTotalAmount(totalAmount);
        order.setStatus(status);
    }

    public void deleteOrder(Order order) {
        if (order == null) {
            return;
        }
        orders.remove(order);
    }
}