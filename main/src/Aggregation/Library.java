public class Library {
    String name;
    int year;
    Book[] books;

    Library(String a, int b, Book[] c){
        this.name = a;
        this.year = b;
        this.books = c;
    }

    void displayInfo(){
        System.out.println(this.name + " (Founded: " + this.year + ")");
        System.out.println("Books Available: ");
        for(Book book : books){
            book.displayInfo();
        }
    }
}
