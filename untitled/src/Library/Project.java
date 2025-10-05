package Library;
class Library1 {
    String[] books;
    int no_of_books = 0;
    Library1()
    {
        this.books = new String[100];
        this.no_of_books = 0;
    }
    public void addBook(String book_name) {
        this.books[no_of_books] = book_name;
        no_of_books++;//iska matlab ek index prr ek book chali jayegi
        System.out.println(book_name + " Book added successfully");
    }
    public void ShowAvailableBooks() {
        System.out.println("Available Books are:");
        for (int i = 0; i < no_of_books; i++) {
            if(books==null){
                continue;
            }
            System.out.println(this.books[i]);
        }
    }
    void issueBook(String book_name) {
            for (int i = 0; i < no_of_books; i++) {
            if (this.books[i].equals(book_name)) {
                System.out.println(book_name + " Book issued successfully");
               this.books[i]=null;
               return;
            }
        }
        System.out.println("Sorry this book is not available");
    }
    void returnBook(String book_name) {
        addBook(book_name);
        for (int i = 0; i < no_of_books; i++) {}
    }
}
    public class Project {
        public static void main(String[] args) {
            Library1 central = new Library1();
            central.addBook("Harry Potter");
            central.addBook("CPP");
            central.addBook("Java");
            central.ShowAvailableBooks();
            central.issueBook("Harry Potter");
            central.ShowAvailableBooks();
            central.returnBook("Harry Potter");
            central.ShowAvailableBooks();
        }
    }
