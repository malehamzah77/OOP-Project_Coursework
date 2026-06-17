import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;
    private ArrayList<Member> members;
    private ArrayList<Loan> loans;
    
    public Library() {
        books = new ArrayList<Book>();
        members = new ArrayList<Member>();
        loans = new ArrayList<Loan>();
    }
    
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Added: " + book.getTitle());
    }
    
    public void registerMember(Member member) {
        members.add(member);
        System.out.println("Registered: " + member.getName());
    }
    
    public void lendBook(String isbn, String memberId) {
        Book book = findBookByIsbn(isbn);
        Member member = findMemberById(memberId);
        
        if (book == null) {
            System.out.println("ERROR: Book not found!");
            return;
        }
        
        if (member == null) {
            System.out.println("ERROR: Member not found!");
            return;
        }
        
        if (book.isAvailable() == false) {
            System.out.println("ERROR: Book is already on loan!");
            return;
        }
        
        book.setAvailable(false);
        String borrowDate = "2026-06-17";
        String dueDate = "2026-07-01";
        Loan loan = new Loan(member, book, borrowDate, dueDate);
        loans.add(loan);
        member.addLoan(loan);
        System.out.println("SUCCESS: " + book.getTitle() + " lent to " + member.getName());
    }
    
    public void returnBook(String isbn) {
        Book book = findBookByIsbn(isbn);
        
        if (book == null) {
            System.out.println("ERROR: Book not found!");
            return;
        }
        
        if (book.isAvailable()) {
            System.out.println("ERROR: Book is not on loan!");
            return;
        }
        
        Loan loanToRemove = null;
        for (Loan loan : loans) {
            if (loan.getBook().equals(book)) {
                loanToRemove = loan;
                break;
            }
        }
        
        if (loanToRemove != null) {
            loans.remove(loanToRemove);
            loanToRemove.getMember().removeLoan(loanToRemove);
            book.setAvailable(true);
            System.out.println("SUCCESS: " + book.getTitle() + " returned");
        }
    }
    
    public Book searchBookByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }
    
    private Book findBookByIsbn(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        return null;
    }
    
    private Member findMemberById(String memberId) {
        for (Member member : members) {
            if (member.getMemberId().equals(memberId)) {
                return member;
            }
        }
        return null;
    }
    
    public void displayAllBooks() {
        System.out.println("=== ALL BOOKS ===");
        for (Book book : books) {
            System.out.println(book);
        }
    }
    
    public void displayAllMembers() {
        System.out.println("=== ALL MEMBERS ===");
        for (Member member : members) {
            System.out.println(member);
        }
    }
    
    public void displayAllLoans() {
        System.out.println("=== ACTIVE LOANS ===");
        if (loans.isEmpty()) {
            System.out.println("No active loans");
        } else {
            for (Loan loan : loans) {
                System.out.println(loan);
            }
        }
    }
}