import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);
    private static final Library library = new Library();

    public static void main(String[] args) {
        System.out.println("=== " + LibraryConfig.APP_NAME + " ===");
        boolean run = true;
        while (run) {
            System.out.println("\n1 Books  2 Members  3 Loans  4 Reports  0 Exit");
            switch (integer("Option: ")) {
                case 1: booksMenu(); break;
                case 2: membersMenu(); break;
                case 3: loansMenu(); break;
                case 4: library.printReports(); break;
                case 0: run = false; break;
                default: System.out.println("Invalid option.");
            }
        }
        in.close();
    }
    private static int integer(String prompt) {
        while (true) { System.out.print(prompt); try { return Integer.parseInt(in.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a valid integer."); } }
    }
    private static String text(String prompt) { System.out.print(prompt); return in.nextLine().trim(); }
    private static void booksMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\nBOOKS: 1 Add 2 Edit 3 Delete 4 List 5 Find code 6 Search title 7 Search author 8 Available 9 Unavailable 0 Back");
            switch (integer("Option: ")) {
                case 1:
                    try { Book b = new Book(integer("Code: "), text("Title: "), text("Author: "), text("Publisher: "), integer("Year: "), integer("Copies: "));
                        if (library.addBook(b)) System.out.println("Added."); else { Book.decreaseBookCount(); System.out.println("Duplicate code."); } }
                    catch (IllegalArgumentException e) { System.out.println(e.getMessage()); } break;
                case 2: {
                    int id = integer("Code: "); Book b = library.findBookByCode(id);
                    if (b == null) System.out.println("Not found.");
                    else System.out.println(library.updateBook(id, text("Title: "), text("Author: "), text("Publisher: "), integer("Year: "), integer("Total copies: ")) ? "Updated." : "Update failed.");
                    break;
                }
                case 3: System.out.println(library.deleteBook(integer("Code: ")) ? "Deleted." : "Cannot delete (not found or currently borrowed)."); break;
                case 4: library.displayAllBooks(); break;
                case 5: { Book b = library.findBookByCode(integer("Code: ")); if (b == null) System.out.println("Not found."); else b.displayInfo(); break; }
                case 6: showBooks(library.searchBooksByTitle(text("Title: "))); break;
                case 7: showBooks(library.searchBooksByAuthor(text("Author: "))); break;
                case 8: library.displayBooksByAvailability(true); break;
                case 9: library.displayBooksByAvailability(false); break;
                case 0: back = true; break;
                default: System.out.println("Invalid option.");
            }
        }
    }
    private static void showBooks(ArrayList<Book> list) { if (list.isEmpty()) System.out.println("No results."); else for (Book b : list) b.displayInfo(); }
    private static void membersMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\nMEMBERS: 1 Add student 2 Add teacher 3 Edit 4 Delete 5 Find ID 6 Search name 7 Search phone 8 List 0 Back");
            switch (integer("Option: ")) {
                case 1: addMember(true); break;
                case 2: addMember(false); break;
                case 3: {
                    int id = integer("Member ID: "); Person p = library.findMemberById(id);
                    if (p == null) { System.out.println("Not found."); break; }
                    String a = text("First name: "), b = text("Last name: "), c = text("Phone: ");
                    String d = p instanceof Student ? text("Field of study: ") : text("Specialty: ");
                    String e = p instanceof Student ? text("Student number: ") : text("Academic rank: ");
                    System.out.println(library.updateMember(id,a,b,c,d,e) ? "Updated." : "Update failed."); break;
                }
                case 4: System.out.println(library.deleteMember(integer("Member ID: ")) ? "Deleted." : "Cannot delete (not found or has open loans)."); break;
                case 5: { Person p = library.findMemberById(integer("Member ID: ")); if (p == null) System.out.println("Not found."); else p.displayInfo(); break; }
                case 6: showMembers(library.searchMembersByName(text("Name: "))); break;
                case 7: showMembers(library.searchMembersByPhone(text("Phone: "))); break;
                case 8: library.displayAllMembers(); break;
                case 0: back = true; break;
                default: System.out.println("Invalid option.");
            }
        }
    }
    private static void addMember(boolean student) {
        int id = integer("Membership ID: "); String first = text("First name: "), last = text("Last name: "), phone = text("Phone: ");
        try {
            Person p = student ? new Student(id, first, last, phone, text("Field of study: "), text("Student number: "))
                               : new Teacher(id, first, last, phone, text("Specialty: "), text("Academic rank: "));
            if (library.addMember(p)) System.out.println("Registered.");
            else { Person.decreaseMemberCount(); System.out.println("Duplicate membership ID."); }
        } catch (IllegalArgumentException e) { System.out.println("Registration failed: " + e.getMessage()); }
    }
    private static void showMembers(ArrayList<Person> list) { if (list.isEmpty()) System.out.println("No results."); else for (Person p : list) p.displayInfo(); }
    private static void loansMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\nLOANS: 1 Borrow 2 Return 3 All records 4 Open loans 5 Member history 6 Currently borrowed books 0 Back");
            switch (integer("Option: ")) {
                case 1: {
                    int member = integer("Member ID: "), code = integer("Book code: ");
                    Loan l = library.borrowBook(member, code, text("Loan date: "), text("Due date: "));
                    System.out.println(l == null ? "Borrow failed (check member, book, stock, and limit)." : "Borrowed. Loan ID: " + l.getLoanId()); break;
                }
                case 2: System.out.println(library.returnBook(integer("Loan ID: "), text("Return date: ")) ? "Returned." : "Return failed."); break;
                case 3: library.displayAllLoans(); break;
                case 4: library.displayOpenLoans(); break;
                case 5: library.displayLoansForMember(integer("Member ID: ")); break;
                case 6: library.displayBorrowedBooks(); break;
                case 0: back = true; break;
                default: System.out.println("Invalid option.");
            }
        }
    }
}