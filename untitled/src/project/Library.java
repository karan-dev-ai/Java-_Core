package project;
class library {
    String[] books;
    int no_of_books=0;
    library() {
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
public class Library {
    public static void main(String[] args) {
        library central=new library();
        central.addBook("Harry Potter");
        central.ShowAvailableBooks();
    }
}
