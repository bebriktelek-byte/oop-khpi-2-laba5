public class Main {
    public static void main(String[] args) {
        System.out.println("========== ЕЛЕКТРОННИЙ МАГАЗИН ==========\n");

        Product genericProduct = new Product("P001", "USB Cable", 15.99);
        System.out.println("1. " + genericProduct.getDescription());

        ComputerDevice desktop = new ComputerDevice("C001", "Office PC", 599.99,
                "Dell", 16);
        System.out.println("2. " + desktop.getDescription());

        Laptop laptop = new Laptop("L001", "Ultrabook", 1299.99,
                "Apple", 16, 1.3, 13.3);
        System.out.println("3. " + laptop.getDescription());
        laptop.portableInfo();

        GamingLaptop gamingLaptop = new GamingLaptop("G001", "Predator Helios", 1999.99,
                "Acer", 32, 2.5, 15.6,
                "NVIDIA RTX 4080", 240);
        System.out.println("4. " + gamingLaptop.getDescription());
        gamingLaptop.runGame("Cyberpunk 2077");

        Workstation workstation = new Workstation("W001", "ThinkStation", 3499.99,
                "Lenovo", 64,
                "Intel Xeon W-2400", true);
        System.out.println("5. " + workstation.getDescription());
        workstation.render3DModel("Architecture_project");

        System.out.println("\n========== ДЕМОНСТРАЦІЯ SUPER ==========");
        System.out.println("Перевизначення getDescription() викликає ланцюжок:");
        System.out.println("GamingLaptop.getDescription() ->");
        System.out.println("  Laptop.getDescription() ->");
        System.out.println("    ComputerDevice.getDescription() ->");
        System.out.println("      Product.getDescription()");

        System.out.println("\n========== ПОЛІМОРФІЗМ ==========");
        Product productRef = gamingLaptop;
        System.out.println("Через посилання Product: " + productRef.getDescription());
    }
}