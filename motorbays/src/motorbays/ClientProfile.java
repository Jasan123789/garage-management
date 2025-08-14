package motorbays;

public class ClientProfile {
    private String name;
    private String contact;
    private boolean isRegistered;

    public ClientProfile(String name, String contact, boolean isRegistered) {
        this.name = name;
        this.contact = contact;
        this.isRegistered = isRegistered;
    }

    public String getName() {
        return name;
    }

    public String getContact() {
        return contact;
    }

    public boolean isRegistered() {
        return isRegistered;
    }

    public void upgradeToRegistered() {
        this.isRegistered = true;
    }
}
