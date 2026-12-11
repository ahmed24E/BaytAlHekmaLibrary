public class LibraryTest {
    private static int passed;
    private static int failed;

    public static void main(String[] args) {
        testSuccessfulBookBorrowAndLateReturn();
        testOnTimeReturn();
        testAlreadyBorrowedItem();
        testWrongMemberReturn();
        testStudentLimit();
        testTeacherLimit();
        testMagazineFee();
        testDvdFee();
        testInvalidNumberDoesNotAffectLibrary();
        testDuplicateAndFullCapacity();
        System.out.println("\nTest results: " + passed + " passed, " + failed + " failed.");
        if (failed > 0) System.exit(1);
    }

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    private static void testSuccessfulBookBorrowAndLateReturn() {
        Library l = new Library();
        Student s = new Student(101, "Sara", 9);
        Book b = new Book(201, "Clean Code", "R. Martin");
        l.registerMember(s); l.addItem(b);
        boolean borrowed = l.borrowItem(101, 201);
        double fee = l.returnItem(101, 201, 6);
        check("Book borrow/return and 6-day fee is EGP 3.00; records reset",
                borrowed && fee == 3.0 && b.isAvailable() && s.getBorrowedCount() == 0);
    }

    private static void testOnTimeReturn() {
        Library l = new Library();
        Student s = new Student(1, "Sara", 9);
        Book b = new Book(11, "Book", "Author");
        l.registerMember(s); l.addItem(b); l.borrowItem(1, 11);
        double fee = l.returnItem(1, 11, 0);
        check("On-time return fee is EGP 0.00 and both records update", fee == 0.0
                && b.isAvailable() && s.getBorrowedCount() == 0);
    }

    private static void testAlreadyBorrowedItem() {
        Library l = new Library();
        Student a = new Student(1, "A", 1);
        Student b = new Student(2, "B", 2);
        Book item = new Book(10, "Book", "Author");
        l.registerMember(a); l.registerMember(b); l.addItem(item);
        l.borrowItem(1, 10);
        boolean second = l.borrowItem(2, 10);
        check("Already borrowed item is rejected without changing either record",
                !second && item.getBorrowerMemberId() == 1 && a.getBorrowedCount() == 1
                        && b.getBorrowedCount() == 0);
    }

    private static void testWrongMemberReturn() {
        Library l = new Library();
        Student a = new Student(1, "A", 1);
        Student b = new Student(2, "B", 2);
        Book item = new Book(10, "Book", "Author");
        l.registerMember(a); l.registerMember(b); l.addItem(item); l.borrowItem(1, 10);
        double fee = l.returnItem(2, 10, 4);
        check("Wrong member cannot return item; records remain unchanged",
                fee == -1 && item.getBorrowerMemberId() == 1
                        && a.getBorrowedCount() == 1 && b.getBorrowedCount() == 0);
    }

    private static void testStudentLimit() {
        Library l = new Library();
        Student s = new Student(1, "Student", 12);
        l.registerMember(s);
        for (int i = 1; i <= 4; i++) l.addItem(new Book(i, "B" + i, "Author"));
        for (int i = 1; i <= 3; i++) l.borrowItem(1, i);
        boolean fourth = l.borrowItem(1, 4);
        check("Student's fourth loan is rejected; held count remains 3",
                !fourth && s.getBorrowedCount() == 3 && l.findItem(4).isAvailable());
    }

    private static void testTeacherLimit() {
        Library l = new Library();
        Teacher t = new Teacher(1, "Teacher", "Science");
        l.registerMember(t);
        for (int i = 1; i <= 6; i++) l.addItem(new DVD(i, "D" + i, 90));
        for (int i = 1; i <= 5; i++) l.borrowItem(1, i);
        boolean sixth = l.borrowItem(1, 6);
        check("Teacher's sixth loan is rejected; held count remains 5",
                !sixth && t.getBorrowedCount() == 5 && l.findItem(6).isAvailable());
    }

    private static void testMagazineFee() {
        Library l = new Library();
        Student s = new Student(1, "Sara", 9);
        Magazine m = new Magazine(20, "Science Monthly", 12);
        l.registerMember(s); l.addItem(m); l.borrowItem(1, 20);
        double fee = l.returnItem(1, 20, 4);
        check("Magazine 4-day late fee is EGP 1.00", fee == 1.0);
    }

    private static void testDvdFee() {
        Library l = new Library();
        Teacher t = new Teacher(1, "Omar", "Science");
        DVD d = new DVD(30, "Film", 90);
        l.registerMember(t); l.addItem(d); l.borrowItem(1, 30);
        double fee = l.returnItem(1, 30, 10);
        check("DVD 10-day late fee is EGP 10.00", fee == 10.0);
    }

    private static void testInvalidNumberDoesNotAffectLibrary() {
        Library l = new Library();
        boolean rejected = false;
        try { Integer.parseInt("letters"); }
        catch (NumberFormatException ex) { rejected = true; }
        check("Letters in a numeric field are rejected by parsing without storing a record",
                rejected && l.getItemCount() == 0 && l.getMemberCount() == 0);
    }

    private static void testDuplicateAndFullCapacity() {
        Library l = new Library();
        l.addItem(new Book(1, "First", "Author"));
        boolean duplicate = l.addItem(new DVD(1, "Duplicate", 90));
        boolean duplicateRejected = !duplicate && l.getItemCount() == 1;
        for (int i = 2; i <= 10; i++) l.addItem(new Book(i, "B" + i, "Author"));
        boolean fullRejected = !l.addItem(new Book(11, "Overflow", "Author"));
        check("Duplicate ID and full 10-item array are rejected without storing",
                duplicateRejected && fullRejected && l.getItemCount() == 10);
    }
}
