public class Workstation extends ComputerDevice {
    private String cpuModel;
    private boolean hasEccMemory;

    public Workstation(String productId, String name, double price,
                       String brand, int ramSizeGB,
                       String cpuModel, boolean hasEccMemory) {
        super(productId, name, price, brand, ramSizeGB);
        this.cpuModel = cpuModel;
        this.hasEccMemory = hasEccMemory;
    }

    public String getCpuModel() {
        return cpuModel;
    }

    public void setCpuModel(String cpuModel) {
        this.cpuModel = cpuModel;
    }

    public boolean isHasEccMemory() {
        return hasEccMemory;
    }

    public void setHasEccMemory(boolean hasEccMemory) {
        this.hasEccMemory = hasEccMemory;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", CPU: " + cpuModel + ", ECC Memory: " + (hasEccMemory ? "yes" : "no");
    }

    public void render3DModel(String modelName) {
        System.out.println("Rendering 3D model '" + modelName + "' on " + getName() + " workstation");
    }

    @Override
    public String toString() {
        return "Workstation{" +
                "cpuModel='" + cpuModel + '\'' +
                ", hasEccMemory=" + hasEccMemory +
                ", " + super.toString() +
                '}';
    }
}