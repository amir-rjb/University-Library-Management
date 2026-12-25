public class Student extends Person {
    private String fieldOfStudy, studentNumber;
    public Student(int id, String first, String last, String phone, String field, String number) {
        super(id, first, last, phone); setFieldOfStudy(field); setStudentNumber(number);
    }
    public Student(int id, String first, String last, String field, String number) { this(id, first, last, "Not provided", field, number); }
    public String getFieldOfStudy() { return fieldOfStudy; }
    public void setFieldOfStudy(String v) { if (v == null || v.trim().isEmpty()) throw new IllegalArgumentException("Field of study cannot be empty."); fieldOfStudy = v.trim(); }
    public String getStudentNumber() { return studentNumber; }
    public void setStudentNumber(String v) { if (v == null || v.trim().isEmpty()) throw new IllegalArgumentException("Student number cannot be empty."); studentNumber = v.trim(); }
    @Override public int getBorrowLimit() { return LibraryConfig.STUDENT_BORROW_LIMIT; }
    @Override public String getMemberType() { return "Student"; }
    @Override public void displayInfo() {
        System.out.println("Membership ID : " + getMembershipId());
        System.out.println("Name          : " + getFullName());
        System.out.println("Phone         : " + getPhoneNumber());
        System.out.println("Member type   : Student");
        System.out.println("Field of study: " + fieldOfStudy);
        System.out.println("Student number: " + studentNumber);
        System.out.println("Borrow limit  : " + getBorrowLimit());
    }
}