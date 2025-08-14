package motorbays.tests;

import motorbays.*;

public class MotorbaySystemTest {
    public static void main(String[] args) {
        MotorbaySystem system = new MotorbaySystem();

        // Create and register a client
        ClientProfile client = new ClientProfile("Anita", "9990011223", false);
        system.registerClient(client);

        // Register mechanic
        system.registerMechanic("Ravi");

        // Create task assigned to the mechanic and linked to the client
        ServiceTask task = new ServiceTask("T002", "KA05MN1234", "Oil change", "Ravi", client);
        system.addTask(task);

        // Test: Task is stored and pending
        if (system.getTasksForMechanic("Ravi").size() == 1) {
            System.out.println("PASS: Task correctly assigned to mechanic Ravi.");
        } else {
            System.out.println("FAIL: Task not found under assigned mechanic.");
        }

        // Test: Task can be marked complete and filtered out
        task.markCompleted();
        if (system.getTasksForMechanic("Ravi").isEmpty()) {
            System.out.println("PASS: Completed task no longer listed as pending.");
        } else {
            System.out.println("FAIL: Completed task still appears in pending list.");
        }
    }
}
