import org.openjdk.jol.info.ClassLayout;
import org.openjdk.jol.info.GraphLayout;
import org.openjdk.jol.vm.VM;

public class JolAnalysis {
    public static void main(String[] args) {
        System.out.println("========== JOL-АНАЛІЗ КЛАСУ GAMING LAPTOP ==========\n");

        GamingLaptop gamingLaptop = new GamingLaptop("G001", "Predator Helios", 1999.99,
                "Acer", 32, 2.5, 15.6,
                "NVIDIA RTX 4080", 240);

        System.out.println("=== Інформація про JVM ===");
        System.out.println(VM.current().details());

        System.out.println("\n=== Схема класу GamingLaptop ===");
        System.out.println(ClassLayout.parseClass(GamingLaptop.class).toPrintable());

        System.out.println("\n=== Схема екземпляра ===");
        System.out.println(ClassLayout.parseInstance(gamingLaptop).toPrintable());

        System.out.println("\n=== Граф об'єктів ===");
        System.out.println(GraphLayout.parseInstance(gamingLaptop).toPrintable());

        System.out.println("\n=== Загальний розмір ===");
        System.out.println("Розмір об'єкта: " + GraphLayout.parseInstance(gamingLaptop).totalSize() + " байт");

        System.out.println("\n=== АНАЛІЗ СТАНУ НА КОЖНОМУ РІВНІ ===");
        System.out.println("Product: productId, name, price");
        System.out.println("ComputerDevice: brand, ramSizeGB");
        System.out.println("Laptop: weightKg, screenSizeInches");
        System.out.println("GamingLaptop: gpuModel, refreshRateHz");
        System.out.println("\nВисновок: об'єкт GamingLaptop містить ПОЛЯ ВСІХ рівнів ієрархії");
        System.out.println("Це один цілісний об'єкт у пам'яті, а не набір вкладених об'єктів.");
    }
}