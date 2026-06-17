import java.util.ArrayList;

public class Member {
    private String memberId;
    private String name;
    private ArrayList<Loan> loans;
    
    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.loans = new ArrayList<Loan>();
    }
    
    public String getMemberId() {
        return memberId;
    }
    
    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public ArrayList<Loan> getLoans() {
        return loans;
    }
    
    public void addLoan(Loan loan) {
        loans.add(loan);
    }
    
    public void removeLoan(Loan loan) {
        loans.remove(loan);
    }
    
    public String toString() {
        return "Member: " + name + " (ID: " + memberId + ") Loans: " + loans.size();
    }
}