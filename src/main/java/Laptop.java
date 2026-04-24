public class Laptop extends ComputerDevice {
    private double weightKg;
    private double screenSizeInches;

    public Laptop(String productId, String name, double price,
                  String brand, int ramSizeGB,
                  double weightKg, double screenSizeInches) {
        super(productId, name, price, brand, ramSizeGB);
        this.weightKg = weightKg;
        this.screenSizeInches = screenSizeInches;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(double weightKg) {
        this.weightKg = weightKg;
    }

    public double getScreenSizeInches() {
        return screenSizeInches;
    }

    public void setScreenSizeInches(double screenSizeInches) {
        this.screenSizeInches = screenSizeInches;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", weight: " + weightKg + "kg, screen: " + screenSizeInches + "\"";
    }

    // final метод - не може бути перевизначений у нащадках
    public final void portableInfo() {
        System.out.println("This is a portable device. Weight: " + weightKg + "kg");
    }

    @Override
    public String toString() {
        return "Laptop{" +
                "weightKg=" + weightKg +
                ", screenSizeInches=" + screenSizeInches +
                ", " + super.toString() +
                '}';
    }
}