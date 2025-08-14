package motorbays;

public class AutoTechnician extends SystemUser {
    public AutoTechnician(String username) {
        super(username, "Mechanic");
    }

    @Override
    public void displayMenu() {
        System.out.println("1. View Assigned Tasks");
        System.out.println("2. Complete Task");
        System.out.println("3. Logout");
        System.out.println("4. Switch User");
        System.out.println("5. Exit Application");
    }
}
