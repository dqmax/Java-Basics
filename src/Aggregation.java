public class Aggregation {
    public static void main(String[] args) {
        // one object contains another object as part of his structure (ex. books)
        // object can exist independently

        Book book1 = new Book("Odyssey", 500);
        Book book2 = new Book("Crime And Punishment", 620);
        Book book3 = new Book("Alice in Wonderland", 450);
        Book[] books = {book1, book2, book3};

        Library library = new Library("MyLibrary", 2006, books);
        library.displayInfo();
    }
}

class Book {
    String title;
    int pages;

    Book(String title, int pages){
        this.title = title;
        this.pages = pages;
    }

    public String displayInfo(){
        return "Title: " + this.title + "\nPages: " + this.pages;
    }
}

class Library {
    String name;
    int year;
    Book[] books;

    Library(String name, int year,  Book[] books){
        this.name = name;
        this.year = year;
        this.books = books;
    }

    void displayInfo(){
        System.out.println("Name: " + this.name + " Year: " + this.year);
        for (Book book : this.books){
            System.out.println(book.displayInfo());
        }
    }
}
