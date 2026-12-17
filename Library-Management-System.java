import java.util.ArrayList;

public class LibraryManagement {

    public static void main(String[] args) {

        ArrayList<String> books = new ArrayList<>();

        books.add("Java Programming");
        books.add("Python Basics");
        books.add("Data Structures");

        System.out.println("Available Books:");

        for (String book : books) {
            System.out.println(book);
        }

        books.remove("Python Basics");

        System.out.println("After issuing a book:");

        for (String book : books) {
            System.out.println(book);
        }
    }
}

Available Books:
Java Programming
Python Basics
Data Structures
After issuing a book:
Java Programming
Data Structures
