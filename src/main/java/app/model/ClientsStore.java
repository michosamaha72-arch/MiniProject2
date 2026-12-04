package app.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ClientsStore {
    private static final ClientsStore INSTANCE = new ClientsStore();
    private final ObservableList<Client> clients = FXCollections.observableArrayList();
    private int nextId = 1;

    private ClientsStore() {
        addClient("Nadia Haddad", "nadia@example.com", "+961 70 111222", "Beirut");
        addClient("Karim Khoury", "karim@example.com", "+961 71 333444", "Jounieh");
    }

    public static ClientsStore getInstance() {
        return INSTANCE;
    }

    public ObservableList<Client> getClients() {
        return clients;
    }

    public void addClient(String fullName, String email, String phone, String city) {
        clients.add(new Client(nextId++, fullName, email, phone, city));
    }

    public void updateClient(Client client, String fullName, String email, String phone, String city) {
        if (client == null) {
            return;
        }
        client.setFullName(fullName);
        client.setEmail(email);
        client.setPhone(phone);
        client.setCity(city);
    }

    public void deleteClient(Client client) {
        if (client != null) {
            clients.remove(client);
        }
    }
}