public class Book {
    String name;
    int pages;

    Book(String a, int b){
        this.name = a;
        this.pages = b;
    }

    void displayInfo(){
        System.out.println(this.name + " (" + this.pages + ")");
    }

}
