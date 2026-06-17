public class LibraryDemo {
    public static void main(String[] args) {
        Library library = new Library();
        
        System.out.println(" CREATING BOOKS ");
        Book book1 = new Book("ISBN001", "Java Programming", "John Doe");
        Book book2 = new Book("ISBN002", "Data Structures", "Jane Smith");
        Book book3 = new Book("ISBN003", "Algorithms", "Bob Johnson");
        
        System.out.println(" CREATING MEMBERS ");
        Member member1 = new Member("M001", "Alice");
        Member member2 = new Member("M002", "Bob");
        
        System.out.println(" ADDING TO LIBRARY ");
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.registerMember(member1);
        library.registerMember(member2);
        
        library.displayAllBooks();
        library.displayAllMembers();
        library.displayAllLoans();
        
        System.out.println(" LENDING BOOKS ");
        library.lendBook("ISBN001", "M001");
        library.lendBook("ISBN002", "M001");
        
        library.displayAllBooks();
        library.displayAllMembers();
        library.displayAllLoans();
        
        System.out.println("TRYING TO LEND ALREADY LOANED BOOK ");
        library.lendBook("ISBN001", "M002");
        
        System.out.println(" RETURNING BOOK");
        library.returnBook("ISBN001");
        
        library.displayAllBooks();
        library.displayAllMembers();
        library.displayAllLoans();
        
        System.out.println(" SEARCHING FOR BOOK ");
        Book found = library.searchBookByTitle("Data Structures");
        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("Book not found");
        }
    }
}