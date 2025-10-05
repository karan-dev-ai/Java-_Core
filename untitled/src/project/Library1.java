package project;
class library1 {
    String[] books;
    int no_of_books=0;
    library1() {
        this.books=new String[100];
        this.no_of_books=0;
    }
    public void addBook(String book_name){
        this.books[no_of_books]=book_name;
        no_of_books++;//iska matlab ek index prr ek book chali jayegi
        System.out.println(book_name+"Book added successfully");
    }
    public void ShowAvailableBooks(){
        System.out.println("Available Books are:");
        for(int i=0;i<no_of_books;i++){
            System.out.println(this.books[i]);
        }
    }
}
public class Library1 {
    public static void main(String[] args) {
        library1 central=new library1();
        central.addBook("Harry Potter");
        central.ShowAvailableBooks();
    }
}
