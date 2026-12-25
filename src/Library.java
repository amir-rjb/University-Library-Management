import java.util.ArrayList;

public class Library {
    private final ArrayList<Book> books = new ArrayList<>();
    private final ArrayList<Person> members = new ArrayList<>();
    private final ArrayList<Loan> loans = new ArrayList<>();
    private int nextLoanId = 1;

    public boolean addBook(Book b) { if (b == null || findBookByCode(b.getBookCode()) != null) return false; books.add(b); return true; }
    public Book findBookByCode(int code) { for (Book b : books) if (b.getBookCode() == code) return b; return null; }
    public ArrayList<Book> searchBooksByTitle(String s) { ArrayList<Book> r = new ArrayList<>(); if (s != null) for (Book b : books) if (b.getTitle().toLowerCase().contains(s.trim().toLowerCase())) r.add(b); return r; }
    public ArrayList<Book> searchBooksByAuthor(String s) { ArrayList<Book> r = new ArrayList<>(); if (s != null) for (Book b : books) if (b.getAuthor().toLowerCase().contains(s.trim().toLowerCase())) r.add(b); return r; }
    public boolean updateBook(int code, String title, String author, String publisher, int year, int copies) {
        Book b = findBookByCode(code); if (b == null) return false;
        try { b.setTitle(title); b.setAuthor(author); b.setPublisher(publisher); b.setPublicationYear(year); b.setTotalCopies(copies); return true; }
        catch (IllegalArgumentException e) { return false; }
    }
    public boolean deleteBook(int code) { Book b = findBookByCode(code); if (b == null || b.getBorrowedCopies() > 0) return false; books.remove(b); Book.decreaseBookCount(); return true; }
    public void displayAllBooks() { if (books.isEmpty()) { System.out.println("No books registered."); return; } for (Book b : books) b.displayInfo(); }
    public void displayBooksByAvailability(boolean available) { boolean found = false; for (Book b : books) if (b.isAvailable() == available) { b.displayInfo(); found = true; } if (!found) System.out.println(available ? "No available books." : "No unavailable books."); }
    public ArrayList<Book> getBooks() { return new ArrayList<>(books); }

    public boolean addMember(Person p) { if (p == null || findMemberById(p.getMembershipId()) != null) return false; members.add(p); return true; }
    public Person findMemberById(int id) { for (Person p : members) if (p.getMembershipId() == id) return p; return null; }
    public ArrayList<Person> searchMembersByName(String s) { ArrayList<Person> r = new ArrayList<>(); if (s != null) for (Person p : members) if (p.getFullName().toLowerCase().contains(s.trim().toLowerCase())) r.add(p); return r; }
    public ArrayList<Person> searchMembersByPhone(String s) { ArrayList<Person> r = new ArrayList<>(); if (s != null) for (Person p : members) if (p.getPhoneNumber().contains(s.trim())) r.add(p); return r; }
    public boolean updateMember(int id, String first, String last, String phone, String extra1, String extra2) {
        Person p = findMemberById(id); if (p == null) return false;
        try {
            p.setFirstName(first); p.setLastName(last); p.setPhoneNumber(phone);
            if (p instanceof Student) { ((Student)p).setFieldOfStudy(extra1); ((Student)p).setStudentNumber(extra2); }
            else if (p instanceof Teacher) { ((Teacher)p).setSpecialty(extra1); ((Teacher)p).setAcademicRank(extra2); }
            return true;
        } catch (IllegalArgumentException e) { return false; }
    }
    public boolean deleteMember(int id) { Person p = findMemberById(id); if (p == null || hasOpenLoansForMember(id)) return false; members.remove(p); Person.decreaseMemberCount(); return true; }
    public void displayAllMembers() { if (members.isEmpty()) { System.out.println("No members registered."); return; } for (Person p : members) { System.out.println("------------------------------"); p.displayInfo(); } }
    public ArrayList<Person> getMembers() { return new ArrayList<>(members); }

    public int countOpenLoansForMember(int id) { int n = 0; for (Loan l : loans) if (l.getMember().getMembershipId() == id && !l.isReturned()) n++; return n; }
    public boolean hasOpenLoansForMember(int id) { return countOpenLoansForMember(id) > 0; }
    public Loan borrowBook(int memberId, int bookCode, String loanDate, String dueDate) {
        Person p = findMemberById(memberId); Book b = findBookByCode(bookCode);
        if (p == null || b == null || !b.isAvailable() || countOpenLoansForMember(memberId) >= p.getBorrowLimit()) return null;
        Loan l = new Loan(nextLoanId, p, b, loanDate, dueDate); if (!l.borrow()) return null; loans.add(l); nextLoanId++; return l;
    }
    public boolean returnBook(int loanId, String date) { Loan l = findLoanById(loanId); if (l == null || l.isReturned()) return false; if (!l.returnBook()) return false; l.setReturnDate(date); return true; }
    public Loan findLoanById(int id) { for (Loan l : loans) if (l.getLoanId() == id) return l; return null; }
    public void displayAllLoans() { if (loans.isEmpty()) { System.out.println("No loan records."); return; } for (Loan l : loans) l.displayInfo(); }
    public void displayOpenLoans() { boolean found = false; for (Loan l : loans) if (!l.isReturned()) { l.displayInfo(); found = true; } if (!found) System.out.println("There are no open loans."); }
    public void displayLoansForMember(int id) { boolean found = false; for (Loan l : loans) if (l.getMember().getMembershipId() == id) { l.displayInfo(); found = true; } if (!found) System.out.println("No loans found for this member."); }
    public void displayBorrowedBooks() { boolean found = false; for (Book b : books) if (b.getBorrowedCopies() > 0) { b.displayInfo(); found = true; } if (!found) System.out.println("No books are currently borrowed."); }
    public ArrayList<Loan> getLoans() { return new ArrayList<>(loans); }

    public void printReports() {
        int available = 0, borrowed = 0, students = 0, teachers = 0;
        for (Book b : books) { available += b.getAvailableCopies(); borrowed += b.getBorrowedCopies(); }
        for (Person p : members) { if (p instanceof Student) students++; else if (p instanceof Teacher) teachers++; }
        System.out.println("\n========== LIBRARY REPORTS ==========");
        System.out.println("Registered book titles : " + books.size());
        System.out.println("Available copies       : " + available);
        System.out.println("Borrowed copies        : " + borrowed);
        System.out.println("Total members          : " + members.size());
        System.out.println("Students               : " + students);
        System.out.println("Teachers               : " + teachers);
        int max = 0; ArrayList<Book> top = new ArrayList<>();
        for (Book b : books) { int count = 0; for (Loan l : loans) if (l.getBook().getBookCode() == b.getBookCode()) count++;
            if (count > max) { max = count; top.clear(); top.add(b); } else if (count == max && count > 0) top.add(b); }
        System.out.println("\nMost borrowed books:");
        if (top.isEmpty()) System.out.println("No borrowing history yet.");
        else for (Book b : top) System.out.println("- " + b.getTitle() + " | Total loans: " + max);
        System.out.println("\nMembers with open loans:");
        boolean found = false;
        for (Person p : members) { int count = countOpenLoansForMember(p.getMembershipId()); if (count > 0) { System.out.println("- " + p.getFullName() + " | Open loans: " + count); found = true; } }
        if (!found) System.out.println("No members currently have borrowed books.");
        System.out.println("=====================================");
    }
}