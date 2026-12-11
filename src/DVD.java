public class DVD extends LibraryItem {
    private final int durationMinutes;

    public DVD(int catalogueId, String title, int durationMinutes) {
        super(catalogueId, title, 1.00);
        if (durationMinutes <= 0) throw new IllegalArgumentException("Duration must be greater than zero.");
        this.durationMinutes = durationMinutes;
    }

    public int getDurationMinutes() { return durationMinutes; }

    @Override
    public String getExtraDetail() { return "Duration: " + durationMinutes + " minutes"; }
}
