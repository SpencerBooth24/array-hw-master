//import java.awt.print.Book;
import java.sql.SQLOutput;

public class Library {

    public String owner = "Spencer Booth";
    public Book[] allBooks;
    public static void main(String[] args) {
        //TODO: Make an instance of the main class
        Library library = new Library();

    }

    public Library(){

        System.out.println("Welcome to "+ owner + "'s library!!!!!");
        //TODO: Give the array allBooks a size of 10
        allBooks= new Book[10];
        //TODO: Fill the array allBooks with reviews with random ratings from 0 to 10 inclusive
        for (int x= 0; x<allBooks.length;x++){
            allBooks[x]= new Book((int)(Math.random()*10));
        }
        //TODO: print all the ratings in the array allBooks
        allBooks[allBooks.length-1].print();
        //TODO: Call the method averageRating
        averageRating();
    }

    public void averageRating(){
        //TODO: calculate the average rating from the array allBooks and print it
        double total= 0;
        for(int x=0;x<allBooks.length; x++) {
            total = total + allBooks[x].rating;
        }
        System.out.println("Average Rating: " + total/ allBooks.length);


    }
}
