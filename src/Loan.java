public class Loan implements Borrowable {
    private final int loanId;
    private final Person member;
    private final Book book;
    private final String loanDate, dueDate;
    private String returnDate;
    private boolean returned;
    public Loan(int id, Person member, Book book, String loanDate, String dueDate) {
        if (member == null || book == null) throw new IllegalArgumentException("Member and book are required.");
        if (loanDate == null || loanDate.trim().isEmpty() || dueDate == null || dueDate.trim().isEmpty())
            throw new IllegalArgumentException("Loan date and due date are required.");
        loanId = id; this.member = member; this.book = book;
        this.loanDate = loanDate.trim(); this.dueDate = dueDate.trim(); returnDate = ""; returned = false;
    }
    public int getLoanId() { return loanId; }
    public Person getMember() { return member; }
    public Book getBook() { return book; }
    public String getLoanDate() { return loanDate; }
    public String getDueDate() { return dueDate; }
    public String getReturnDate() { return returnDate; }
    public boolean isReturned() { return returned; }
    @Override public boolean borrow() { if (returned) return false; return book.decreaseAvailableCopies(); }
    @Override public boolean returnBook() { if (returned) return false; book.increaseAvailableCopies(); returned = true; return true; }
    public void setReturnDate(String v) { if (v == null || v.trim().isEmpty()) throw new IllegalArgumentException("Return date cannot be empty."); returnDate = v.trim(); }
    public void displayInfo() {
        System.out.println("----------------------------------------");
        System.out.println("Loan ID     : " + loanId);
        System.out.println("Member      : " + member.getFullName() + " (ID: " + member.getMembershipId() + ")");
        System.out.println("Book        : " + book.getTitle() + " (Code: " + book.getBookCode() + ")");
        System.out.println("Loan date   : " + loanDate);
        System.out.println("Due date    : " + dueDate);
        System.out.println("Return date : " + (returned ? returnDate : "Not returned"));
        System.out.println("Status      : " + (returned ? "Returned" : "Open"));
    }
}