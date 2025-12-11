package COREJAVA.CodeOfTheory.Constructor;

public class Student {
    int id;
    String name;
    int age;
    String course;
    Student(int i, String n, int a, String c){
        this.id=i;
        this.name= n;
        this.age=a;
        this.course= c;
    }

    public static void main(String[] args) {
        Student s1= new Student(1,"Dhiraj",23, "Java");
        Student s2= new Student(1,"Ajay",25, "C++");
        Student s3= new Student(1,"Akash",24, "Python");
        System.out.println(s1.name);
    }
}
