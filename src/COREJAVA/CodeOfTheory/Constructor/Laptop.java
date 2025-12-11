package COREJAVA.CodeOfTheory.Constructor;
public class Laptop {
    String brand;
    int ram;
    int storage;
    int price;

    public Laptop(String brand, int ram, int storage, int price) {
        this.brand = brand;
        this.ram = ram;
        this.storage = storage;
        this.price = price;
    }

    public static void main(String[] args) {
        Laptop l1= new Laptop("Dell", 8, 256, 50000);
        Laptop l2= new Laptop("HP", 16, 512, 80000);
        System.out.println(l1.brand);
        System.out.println(l1.price);
        System.out.println(l2.brand);
        System.out.println(l2.ram);
    }
}
