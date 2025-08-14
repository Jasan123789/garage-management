package motorbays.tests;

import motorbays.*;

public class ServiceTaskTest {
    public static void main(String[] args) {
        // Create a dummy client for the task
        ClientProfile client = new ClientProfile("Dummy User", "0000000000", false);

        // Updated constructor with all required parameters
        ServiceTask task = new ServiceTask("T001", "MH12AB1234", "Engine check", "Rahul", client);

        // Test: initial status
        if (!task.isCompleted()) {
            System.out.println("PASS: Task initially not completed.");
        } else {
            System.out.println("FAIL: Task should not be completed initially.");
        }

        // Mark as completed
        task.markCompleted();

        // Test: completion
        if (task.isCompleted()) {
            System.out.println("PASS: Task marked as completed.");
        } else {
            System.out.println("FAIL: Task completion failed.");
        }

        // Test: assigned mechanic
        if (task.getAssignedMechanicName().equals("Rahul")) {
            System.out.println("PASS: Assigned mechanic correctly stored.");
        } else {
            System.out.println("FAIL: Assigned mechanic not stored correctly.");
        }

        // Test: associated client
        if (task.getClient().getName().equals("Dummy User")) {
            System.out.println("PASS: Client info stored correctly.");
        } else {
            System.out.println("FAIL: Client info missing or incorrect.");
        }
    }
}
