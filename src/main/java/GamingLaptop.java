public final class GamingLaptop extends Laptop {
    private String gpuModel;
    private int refreshRateHz;

    public GamingLaptop(String productId, String name, double price,
                        String brand, int ramSizeGB,
                        double weightKg, double screenSizeInches,
                        String gpuModel, int refreshRateHz) {
        super(productId, name, price, brand, ramSizeGB, weightKg, screenSizeInches);
        this.gpuModel = gpuModel;
        this.refreshRateHz = refreshRateHz;
    }

    public String getGpuModel() {
        return gpuModel;
    }

    public void setGpuModel(String gpuModel) {
        this.gpuModel = gpuModel;
    }

    public int getRefreshRateHz() {
        return refreshRateHz;
    }

    public void setRefreshRateHz(int refreshRateHz) {
        this.refreshRateHz = refreshRateHz;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", GPU: " + gpuModel + ", refresh: " + refreshRateHz + "Hz";
    }

    public void runGame(String gameName) {
        System.out.println("Running " + gameName + " on " + getName() + " with " + gpuModel);
    }

    @Override
    public String toString() {
        return "GamingLaptop{" +
                "gpuModel='" + gpuModel + '\'' +
                ", refreshRateHz=" + refreshRateHz +
                ", " + super.toString() +
                '}';
    }
}