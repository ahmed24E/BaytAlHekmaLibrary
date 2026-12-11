public abstract class LibraryItem {
    private final int catalogueId;
    private final String title;
    private final double dailyLateFee;
    private int borrowerMemberId;

    protected LibraryItem(int catalogueId, String title, double dailyLateFee) {
        if (catalogueId <= 0) throw new IllegalArgumentException("Catalogue ID must be positive.");
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Title cannot be blank.");
        if (dailyLateFee < 0) throw new IllegalArgumentException("Daily late fee cannot be negative.");
        this.catalogueId = catalogueId;
        this.title = title.trim();
        this.dailyLateFee = dailyLateFee;
        this.borrowerMemberId = 0;
    }

    public final int getCatalogueId() { return catalogueId; }
    public final String getTitle() { return title; }
    public final int getBorrowerMemberId() { return borrowerMemberId; }
    public final double getDailyLateFee() { return dailyLateFee; }
    public final String getTypeName() { return getClass().getSimpleName(); }

    public final boolean isAvailable() { return borrowerMemberId == 0; }

    public final boolean borrowBy(int memberId) {
        if (memberId <= 0 || !isAvailable()) return false;
        borrowerMemberId = memberId;
        return true;
    }

    public final boolean returnBy(int memberId) {
        if (memberId <= 0 || borrowerMemberId != memberId) return false;
        borrowerMemberId = 0;
        return true;
    }

    public final double calculateLateFee(int daysLate) {
        if (daysLate < 0) throw new IllegalArgumentException("Late days cannot be negative.");
        return daysLate * dailyLateFee;
    }

    public abstract String getExtraDetail();

    public final String getSummary() {
        String status = isAvailable()
                ? "Available"
                : "Borrowed by member ID: " + borrowerMemberId;
        String extra = getExtraDetail();
        return String.format("%-9s | ID: %d | Title: %s | %s | %s",
                getTypeName(), catalogueId, title,
                extra == null || extra.isBlank() ? "No extra details" : extra, status);
    }
}
