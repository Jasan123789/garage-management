package motorbays.tests;

import motorbays.ClientProfile;

public class ClientProfileTest {
    public static void main(String[] args) {
        ClientProfile client = new ClientProfile("Ravi", "9876543210", false);

        if (!client.isRegistered()) {
            System.out.println("PASS: Client initially unregistered.");
        }

        client.upgradeToRegistered();

        if (client.isRegistered()) {
            System.out.println("PASS: Client upgraded to registered.");
        } else {
            System.out.println("FAIL: Client upgrade failed.");
        }
    }
}
