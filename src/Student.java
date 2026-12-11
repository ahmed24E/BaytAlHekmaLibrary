public class Student extends Member {
    private final int grade;

    public Student(int membershipId, String name, int grade) {
        super(membershipId, name, 3);
        if (grade < 1 || grade > 12) throw new IllegalArgumentException("Grade must be from 1 to 12.");
        this.grade = grade;
    }

    public int getGrade() { return grade; }

    @Override
    public String getExtraDetail() { return "Grade: " + grade; }
}
