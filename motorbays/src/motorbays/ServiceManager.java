package motorbays;

public class ServiceManager extends SystemUser {
    public ServiceManager(String username) {
        super(username, "Manager");
    }

    @Override
    public void displayMenu() {
        System.out.println("1. Register Customer");
        System.out.println("2. Assign Task");
        System.out.println("3. View Notifications (Not Implemented)");
        System.out.println("4. Logout");
        System.out.println("5. Switch User");
        System.out.println("6. Exit Application");
    }
}
