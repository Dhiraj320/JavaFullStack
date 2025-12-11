package COREJAVA.CodeOfTheory.Constructor;

public class Product {
    int pid;
    String pname;
    int price;
    String stock;
    Product(int pid, String pname, int price, String stock){
        this.pid=pid;
        this.pname=pname;
        this.price= price;
        this.stock=stock;
    }

    public static void main(String[] args) {
        Product p1= new Product(101, "Laptop", 100000, "Out Of Stock");
        Product p2= new Product(102, "Bag", 500, "In Stock");
        Product p3= new Product(103, "Shoes", 1000, "Stock Available");
        System.out.println(p1.pname);


    }

}
