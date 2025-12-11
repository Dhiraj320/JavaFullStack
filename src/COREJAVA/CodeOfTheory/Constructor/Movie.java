package COREJAVA.CodeOfTheory.Constructor;


public class Movie {

    String title;
    float rating;
    String language;

    public Movie(String title, float rating, String language) {
        this.title = title;
        this.rating = rating;
        this.language = language;
    }

    public static void main(String[] args) {
        Movie m1= new Movie("Hello Brother", 5,"Hindi");
        Movie m2= new Movie("Robot", 4.5f,"English");
        System.out.println(m1.language);
        System.out.println(m1.rating);
    }
}
