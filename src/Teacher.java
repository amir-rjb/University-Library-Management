public class Teacher extends Person {
    private String specialty, academicRank;
    public Teacher(int id, String first, String last, String phone, String specialty, String rank) {
        super(id, first, last, phone); setSpecialty(specialty); setAcademicRank(rank);
    }
    public Teacher(int id, String first, String last, String specialty, String rank) { this(id, first, last, "Not provided", specialty, rank); }
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String v) { if (v == null || v.trim().isEmpty()) throw new IllegalArgumentException("Specialty cannot be empty."); specialty = v.trim(); }
    public String getAcademicRank() { return academicRank; }
    public void setAcademicRank(String v) { if (v == null || v.trim().isEmpty()) throw new IllegalArgumentException("Academic rank cannot be empty."); academicRank = v.trim(); }
    @Override public int getBorrowLimit() { return LibraryConfig.TEACHER_BORROW_LIMIT; }
    @Override public String getMemberType() { return "Teacher"; }
    @Override public void displayInfo() {
        System.out.println("Membership ID : " + getMembershipId());
        System.out.println("Name          : " + getFullName());
        System.out.println("Phone         : " + getPhoneNumber());
        System.out.println("Member type   : Teacher");
        System.out.println("Specialty     : " + specialty);
        System.out.println("Academic rank : " + academicRank);
        System.out.println("Borrow limit  : " + getBorrowLimit());
    }
}