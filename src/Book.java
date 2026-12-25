public class Book {
    private final int bookCode;
    private String title;
    private String author;
    private String publisher;
    private int publicationYear;
    private int totalCopies;
    private int availableCopies;
    private static int bookCount = 0;

    public Book(int bookCode, String title, String author, String publisher, int publicationYear, int totalCopies) {
        this.bookCode = bookCode;
        setTitle(title); setAuthor(author); setPublisher(publisher);
        setPublicationYear(publicationYear); setTotalCopies(totalCopies);
        this.availableCopies = totalCopies;
        bookCount++;
    }
    public Book(int bookCode, String title, String author, int publicationYear, int totalCopies) {
        this(bookCode, title, author, "Not provided", publicationYear, totalCopies);
    }
    public int getBookCode() { return bookCode; }
    public String getTitle() { return title; }
    public void setTitle(String value) { if (value == null || value.trim().isEmpty()) throw new IllegalArgumentException("Book title cannot be empty."); title = value.trim(); }
    public String getAuthor() { return author; }
    public void setAuthor(String value) { if (value == null || value.trim().isEmpty()) throw new IllegalArgumentException("Author cannot be empty."); author = value.trim(); }
    public String getPublisher() { return publisher; }
    public void setPublisher(String value) { if (value == null || value.trim().isEmpty()) throw new IllegalArgumentException("Publisher cannot be empty."); publisher = value.trim(); }
    public int getPublicationYear() { return publicationYear; }
    public void setPublicationYear(int value) { if (value < 0) throw new IllegalArgumentException("Publication year cannot be negative."); publicationYear = value; }
    public int getTotalCopies() { return totalCopies; }
    public int getAvailableCopies() { return availableCopies; }
    public int getBorrowedCopies() { return totalCopies - availableCopies; }
    public void setTotalCopies(int value) {
        if (value < 0 || value < getBorrowedCopies()) throw new IllegalArgumentException("Total copies cannot be negative or less than borrowed copies.");
        int borrowed = getBorrowedCopies(); totalCopies = value; availableCopies = value - borrowed;
    }
    public boolean decreaseAvailableCopies() { if (availableCopies <= 0) return false; availableCopies--; return true; }
    public void increaseAvailableCopies() { if (availableCopies < totalCopies) availableCopies++; }
    public boolean isAvailable() { return availableCopies > 0; }
    public static int getBookCount() { return bookCount; }
    public static void decreaseBookCount() { if (bookCount > 0) bookCount--; }
    public void displayInfo() {
        System.out.println("----------------------------------------");
        System.out.println("Book code       : " + bookCode);
        System.out.println("Title           : " + title);
        System.out.println("Author          : " + author);
        System.out.println("Publisher       : " + publisher);
        System.out.println("Publication year: " + publicationYear);
        System.out.println("Total copies    : " + totalCopies);
        System.out.println("Available copies: " + availableCopies);
        System.out.println("Borrowed copies : " + getBorrowedCopies());
        System.out.println("Status          : " + (isAvailable() ? "Available" : "Unavailable"));
    }
}