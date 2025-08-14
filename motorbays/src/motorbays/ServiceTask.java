package motorbays;

public class ServiceTask {
    private String taskId;
    private String vehicleReg;
    private String description;
    private String assignedMechanicName;
    private ClientProfile client;
    private boolean isCompleted;

    public ServiceTask(String taskId, String vehicleReg, String description, String assignedMechanicName, ClientProfile client) {
        this.taskId = taskId;
        this.vehicleReg = vehicleReg;
        this.description = description;
        this.assignedMechanicName = assignedMechanicName;
        this.client = client;
        this.isCompleted = false;
    }

    public String getTaskId() {
        return taskId;
    }

    public String getVehicleReg() {
        return vehicleReg;
    }

    public String getDescription() {
        return description;
    }

    public String getAssignedMechanicName() {
        return assignedMechanicName;
    }

    public ClientProfile getClient() {
        return client;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void markCompleted() {
        this.isCompleted = true;
    }
}
