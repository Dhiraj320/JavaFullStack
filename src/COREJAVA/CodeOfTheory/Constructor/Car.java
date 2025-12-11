package COREJAVA.CodeOfTheory.Constructor;

public class Car {
    String brand;
    String model;
    int year;
    int price;

    public Car(String brand, String model, int year, int price) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
    }

    public static void main(String[] args) {
        Car c1= new Car("Toyota","Desire",2020, 2000000);
        Car c2= new Car("BMW","Roll",2018, 1900000);
        Car c3= new Car("Mercidies","Defender",2010, 21200000);
        System.out.println(c1.model);

    }
}
