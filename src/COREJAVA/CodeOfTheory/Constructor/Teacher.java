package COREJAVA.CodeOfTheory.Constructor;

public class Teacher {
    int tId;
    String tName;
    String subject;
    int experience;

    public Teacher(int tId, String tName, String subject, int experience) {
        this.tId = tId;
        this.tName = tName;
        this.subject = subject;
        this.experience = experience;
    }

    public static void main(String[] args) {
        Teacher t1= new Teacher(1, "Ekta", "OC", 5);
        Teacher t2= new Teacher(2, "Ankita", "EDC", 3);
        System.out.println(t1.tName);
        System.out.println(t2.tName);
    }
}

