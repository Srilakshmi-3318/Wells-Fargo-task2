package com.wellsfargo.counselor;

import java.util.List;
import java.util.ArrayList;
import
        com.wellsfargo.counselor.entity.Advisor;
import
        com.wellsfargo.counselor.entity.Client;
public class Entrypoint {

    public static void main(String[] args) {
        Advisor advisor = new Advisor(
        "John",
        "Doe",
        "123 Main Street",
        "1234567890",
        "john.doe@email.com"
);

Client client1 = new Client(
        "Alice",
        "Smith",
        "456 Oak Street",
        "9876543210",
        "alice.smith@email.com",
        advisor
);

Client client2 = new Client(
        "Bob",
        "Johnson",
        "789 Pine Street",
        "1122334455",
        "bob.johnson@email.com",
        advisor
);

List<Client> clients = new ArrayList<>();
clients.add(client1);
clients.add(client2);
advisor.setClients(clients);

System.out.println("Advisor: "+
        advisor .getFirstName() + " " +
        advisor .getLastName());
for (Client c :
advisor .getClients()) {
    System.out.println("Client: "
            + c.getFirstName() + " " +
            c.getLastName());
}
}
}
