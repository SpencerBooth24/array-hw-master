import java.sql.SQLOutput;

public class Book {
    
    public int rating;
    public String title;
    public String author;
    
    public Book(int pRating){
        title = "Sooley";
        author = "John Grisham";
        // TODO: set the instance variable to the parameter
        rating=pRating;
        print();

    }

    public void print(){
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Rating: "+rating);
        //TODO: use System.out to print the values of the
        //      instance varibles so the user can see the review


    }

    
}