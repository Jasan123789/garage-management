package motorbays;

import java.util.List;
import java.util.Scanner;

public class ConsoleInterface {
    private Scanner scanner = new Scanner(System.in);
    private MotorbaySystem system = new MotorbaySystem();

    public void start() {
        System.out.println("Welcome to Motorbays System");

        boolean appRunning = true;

        while (appRunning) {
            System.out.print("\nEnter your username: ");
            String username = scanner.nextLine();

            System.out.print("Enter role (manager/mechanic): ");
            String role = scanner.nextLine().toLowerCase();

            SystemUser user;

            if (role.equals("manager")) {
                user = new ServiceManager(username);
            } else if (role.equals("mechanic")) {
                user = new AutoTechnician(username);
                system.registerMechanic(username); // Register the mechanic
            } else {
                System.out.println("Invalid role entered. Try again.");
                continue;
            }

            boolean sessionActive = true;
            while (sessionActive) {
                System.out.println("\nHello, " + user.getUsername());
                user.displayMenu();
                System.out.print("Choose an option: ");

                int choice;
                try {
                    choice = Integer.parseInt(scanner.nextLine());
                } catch (Exception e) {
                    System.out.println("Invalid input.");
                    continue;
                }

                if (user instanceof ServiceManager) {
                    switch (choice) {
                        case 1:
                            System.out.print("Enter customer name: ");
                            String name = scanner.nextLine();
                            System.out.print("Enter contact number: ");
                            String contact = scanner.nextLine();
                            ClientProfile client = new ClientProfile(name, contact, false);
                            system.registerClient(client);
                            System.out.println("Customer registered successfully.");
                            break;

                        case 2:
                            List<ClientProfile> clients = system.getClients();
                            if (clients.isEmpty()) {
                                System.out.println("No customers available. Please register a customer first.");
                                break;
                            }

                            List<String> mechanics = system.getMechanicUsernames();
                            if (mechanics.isEmpty()) {
                                String fallback = "DefaultMech";
                                system.registerMechanic(fallback);
                                System.out.println("No mechanics were available, so fallback mechanic '" + fallback + "' was registered.");
                                mechanics = system.getMechanicUsernames(); // Refresh list
                            }

                            System.out.println("Select customer:");
                            for (int i = 0; i < clients.size(); i++) {
                                System.out.println((i + 1) + ". " + clients.get(i).getName());
                            }
                            System.out.print("Enter choice: ");
                            int clientChoice = Integer.parseInt(scanner.nextLine());
                            if (clientChoice < 1 || clientChoice > clients.size()) {
                                System.out.println("Invalid customer choice.");
                                break;
                            }
                            ClientProfile selectedClient = clients.get(clientChoice - 1);

                            System.out.print("Enter vehicle registration number: ");
                            String reg = scanner.nextLine();
                            System.out.print("Enter task description: ");
                            String desc = scanner.nextLine();

                            System.out.println("Available mechanics:");
                            for (int i = 0; i < mechanics.size(); i++) {
                                System.out.println((i + 1) + ". " + mechanics.get(i));
                            }
                            System.out.print("Choose mechanic number: ");
                            int mechChoice = Integer.parseInt(scanner.nextLine());
                            if (mechChoice < 1 || mechChoice > mechanics.size()) {
                                System.out.println("Invalid mechanic choice.");
                                break;
                            }

                            String mechanicName = mechanics.get(mechChoice - 1);
                            String taskId = "T" + (int) (Math.random() * 1000);
                            ServiceTask task = new ServiceTask(taskId, reg, desc, mechanicName, selectedClient);
                            system.addTask(task);
                            System.out.println("Task assigned to " + mechanicName + " with Task ID: " + taskId);
                            break;

                        case 3:
                            System.out.println("Feature not implemented yet.");
                            break;

                        case 4:
                            System.out.println("Logging out...");
                            sessionActive = false;
                            break;

                        case 5:
                            System.out.println("Switching user...");
                            sessionActive = false;
                            break;

                        case 6:
                            System.out.println("Exiting application.");
                            sessionActive = false;
                            appRunning = false;
                            break;

                        default:
                            System.out.println("Invalid option.");
                    }

                } else if (user instanceof AutoTechnician) {
                    switch (choice) {
                        case 1:
                            List<ServiceTask> myTasks = system.getTasksForMechanic(user.getUsername());
                            if (myTasks.isEmpty()) {
                                System.out.println("No tasks assigned to you.");
                            } else {
                                System.out.println("Your Assigned Tasks:");
                                for (ServiceTask t : myTasks) {
                                    System.out.println("Task ID: " + t.getTaskId());
                                    System.out.println("Customer: " + t.getClient().getName());
                                    System.out.println("Vehicle: " + t.getVehicleReg());
                                    System.out.println("Task: " + t.getDescription());
                                    System.out.println("Status: " + (t.isCompleted() ? "Completed" : "Pending"));
                                    System.out.println("-----------------------------");
                                }
                            }
                            break;

                        case 2:
                            System.out.print("Enter Task ID to mark as completed: ");
                            String taskId = scanner.nextLine();
                            List<ServiceTask> tasks = system.getTasksForMechanic(user.getUsername());
                            boolean found = false;
                            for (ServiceTask t : tasks) {
                                if (t.getTaskId().equalsIgnoreCase(taskId)) {
                                    t.markCompleted();
                                    System.out.println("Task marked as completed.");
                                    found = true;
                                    break;
                                }
                            }
                            if (!found) {
                                System.out.println("Task assigned to you complete on time.");
                            }
                            break;

                        case 3:
                            System.out.println("Logging out...");
                            sessionActive = false;
                            break;

                        case 4:
                            System.out.println("Switching user...");
                            sessionActive = false;
                            break;

                        case 5:
                            System.out.println("Exiting application.");
                            sessionActive = false;
                            appRunning = false;
                            break;

                        default:
                            System.out.println("Invalid option.");
                    }
                }
            }
        }

        scanner.close();
        System.out.println("Application terminated.");
    }
}
