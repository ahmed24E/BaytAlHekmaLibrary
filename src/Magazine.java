public class Magazine extends LibraryItem {
    private final int issueNumber;

    public Magazine(int catalogueId, String title, int issueNumber) {
        super(catalogueId, title, 0.25);
        if (issueNumber <= 0) throw new IllegalArgumentException("Issue number must be greater than zero.");
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() { return issueNumber; }

    @Override
    public String getExtraDetail() { return "Issue: " + issueNumber; }
}
