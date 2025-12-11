package COREJAVA.CodeOfTheory.Constructor;

public class Mobile {
    String company;
    int price;
    int cameraMP;

    public Mobile(String company, int price, int cameraMP) {
        this.company = company;
        this.price = price;
        this.cameraMP = cameraMP;
    }

    public static void main(String[] args) {
        Mobile m1= new Mobile("Oppo", 18000, 32);
        Mobile m2= new Mobile("Vivo", 28000, 48);
        System.out.println(m1.price);
        System.out.println(m2.price);

    }
}
