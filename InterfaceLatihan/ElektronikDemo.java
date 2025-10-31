package InterfaceLatihan;

public class ElektronikDemo {
        public static void main(String[] args) {
        Kipas kipas1 = new Kipas("Angin", 250000, "Putih", "Miyako");
        System.out.println(kipas1.getInfo());
        System.out.println();

        TV tv1 = new TV("LED", 50, 3500000, "Hitam", "Samsung");
        System.out.println(tv1.getInfo());
        System.out.println("\n--- Menaikkan volume TV ---");
        tv1.naikkanVolume(10);
        System.out.println("Volume sekarang: " + tv1.getVolume());
        System.out.println("\n--- Menurunkan volume TV ---");
        tv1.turunkanVolume(5);
        System.out.println("Volume sekarang: " + tv1.getVolume());
        System.out.println();

        Kulkas kulkas1 = new Kulkas(2, 4500000, "Silver", "LG");
        System.out.println(kulkas1.getInfo());
        System.out.println();

        SmartFridge smartFridge1 = new SmartFridge(30, 2, 7500000, "Black", "Samsung");
        System.out.println(smartFridge1.getInfo());
        System.out.println("\n--- Menaikkan volume Smart Fridge ---");
        smartFridge1.naikkanVolume(15);
        System.out.println("Volume sekarang: " + smartFridge1.getVolume());
        System.out.println("\n--- Menurunkan volume Smart Fridge ---");
        smartFridge1.turunkanVolume(10);
        System.out.println("Volume sekarang: " + smartFridge1.getVolume());
    }
}
