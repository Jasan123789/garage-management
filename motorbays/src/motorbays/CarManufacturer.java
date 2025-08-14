package motorbays;

public class CarManufacturer {
    private String name;
    private String supplier;

    public CarManufacturer(String name, String supplier) {
        this.name = name;
        this.supplier = supplier;
    }

    public String getName() {
        return name;
    }

    public String getSupplier() {
        return supplier;
    }
}
