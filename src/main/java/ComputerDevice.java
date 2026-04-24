public class ComputerDevice extends Product {
    private String brand;
    private int ramSizeGB; // RAM in GB

    public ComputerDevice(String productId, String name, double price,
                          String brand, int ramSizeGB) {
        super(productId, name, price);
        this.brand = brand;
        this.ramSizeGB = ramSizeGB;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getRamSizeGB() {
        return ramSizeGB;
    }

    public void setRamSizeGB(int ramSizeGB) {
        this.ramSizeGB = ramSizeGB;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", brand: " + brand + ", RAM: " + ramSizeGB + "GB";
    }

    @Override
    public String toString() {
        return "ComputerDevice{" +
                "brand='" + brand + '\'' +
                ", ramSizeGB=" + ramSizeGB +
                ", " + super.toString() +
                '}';
    }
}