package motorbays;

import java.util.ArrayList;
import java.util.List;

public class MotorbaySystem {
    private List<ClientProfile> clients = new ArrayList<>();
    private List<ServiceTask> tasks = new ArrayList<>();
    private List<String> mechanicUsernames = new ArrayList<>();

    public void registerClient(ClientProfile client) {
        clients.add(client);
    }

    public void registerMechanic(String username) {
        if (!mechanicUsernames.contains(username)) {
            mechanicUsernames.add(username);
        }
    }

    public List<String> getMechanicUsernames() {
        return mechanicUsernames;
    }

    public void addTask(ServiceTask task) {
        tasks.add(task);
    }

    public List<ServiceTask> getTasksForMechanic(String mechanicName) {
        List<ServiceTask> list = new ArrayList<>();
        for (ServiceTask task : tasks) {
            if (task.getAssignedMechanicName().equalsIgnoreCase(mechanicName) && !task.isCompleted()) {
                list.add(task);
            }
        }
        return list;
    }

    public List<ClientProfile> getClients() {
        return clients;
    }
}
