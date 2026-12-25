public abstract class Person {
    private final int membershipId;
    private String firstName, lastName, phoneNumber;
    private static int memberCount = 0;
    public Person(int id, String first, String last, String phone) {
        membershipId = id; setFirstName(first); setLastName(last); setPhoneNumber(phone); memberCount++;
    }
    public Person(int id, String first, String last) { this(id, first, last, "Not provided"); }
    public int getMembershipId() { return membershipId; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String v) { if (v == null || v.trim().isEmpty()) throw new IllegalArgumentException("First name cannot be empty."); firstName = v.trim(); }
    public String getLastName() { return lastName; }
    public void setLastName(String v) { if (v == null || v.trim().isEmpty()) throw new IllegalArgumentException("Last name cannot be empty."); lastName = v.trim(); }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String v) { if (v == null || v.trim().isEmpty()) throw new IllegalArgumentException("Phone number cannot be empty."); phoneNumber = v.trim(); }
    public static int getMemberCount() { return memberCount; }
    public static void decreaseMemberCount() { if (memberCount > 0) memberCount--; }
    public String getFullName() { return firstName + " " + lastName; }
    public abstract int getBorrowLimit();
    public abstract String getMemberType();
    public abstract void displayInfo();
}