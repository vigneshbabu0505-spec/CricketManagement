public abstract class MatchFormat {
    private String formatName;
    private int totalOvers;

    public MatchFormat(String formatName, int totalOvers) {
        this.formatName = formatName;
        this.totalOvers = totalOvers;
    }
    public String getFormatName() { return formatName; }
    public int getTotalOvers() { return totalOvers; }
    public abstract void displayFormatRules();
}