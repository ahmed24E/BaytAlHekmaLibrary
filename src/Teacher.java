public class Teacher extends Member {
    private final String department;

    public Teacher(int membershipId, String name, String department) {
        super(membershipId, name, 5);
        if (department == null || department.isBlank()) throw new IllegalArgumentException("Department cannot be blank.");
        this.department = department.trim();
    }

    public String getDepartment() { return department; }

    @Override
    public String getExtraDetail() { return "Department: " + department; }
}
