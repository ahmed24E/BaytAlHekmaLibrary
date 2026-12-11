public abstract class Member {
    private final int membershipId;
    private final String name;
    private final int borrowingLimit;
    private int borrowedCount;

    protected Member(int membershipId, String name, int borrowingLimit) {
        if (membershipId <= 0) throw new IllegalArgumentException("Membership ID must be positive.");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name cannot be blank.");
        if (borrowingLimit <= 0) throw new IllegalArgumentException("Borrowing limit must be positive.");
        this.membershipId = membershipId;
        this.name = name.trim();
        this.borrowingLimit = borrowingLimit;
        this.borrowedCount = 0;
    }

    public final int getMembershipId() { return membershipId; }
    public final String getName() { return name; }
    public final int getBorrowingLimit() { return borrowingLimit; }
    public final int getBorrowedCount() { return borrowedCount; }

    public final boolean canBorrow() { return borrowedCount < borrowingLimit; }


    public final boolean addBorrowed() {
        if (!canBorrow()) return false;
        borrowedCount++;
        return true;
    }


    public final boolean removeBorrowed() {
        if (borrowedCount <= 0) return false;
        borrowedCount--;
        return true;
    }

    public String getExtraDetail() { return ""; }

    public final String getSummary() {
        String extra = getExtraDetail();
        return String.format("%-9s | ID: %d | Name: %s | %s | Held: %d/%d",
                getClass().getSimpleName(), membershipId, name,
                extra == null || extra.isBlank() ? "No extra details" : extra,
                borrowedCount, borrowingLimit);
    }
}
