import java.util.Random;

public class Match {
    private Team team1;
    private Team team2;
    private MatchFormat format;
    private String tossWinner;
    private String matchWinner;
    
    private int team1Runs;
    private int team2Runs;

    public Match(Team team1, Team team2, MatchFormat format) {
        this.team1 = team1;
        this.team2 = team2;
        this.format = format;
    }

    public void conductToss() {
        Random rand = new Random();
        if (rand.nextBoolean()) {
            tossWinner = team1.getName();
        } else {
            tossWinner = team2.getName();
        }
        System.out.println("TOSS RESULT");
        System.out.println(tossWinner + " won the toss and elected to bat first");
    }

    public void updateScores(int runsTeam1, int runsTeam2) {
        this.team1Runs = runsTeam1;
        this.team2Runs = runsTeam2;
    }

    public void announceWinner() {
        System.out.println("\nMATCH RESULT (" + format.getFormatName() + ")");
        System.out.println(team1.getName() + " scored: " + team1Runs);
        System.out.println(team2.getName() + " scored: " + team2Runs);
        
        if (team1Runs > team2Runs) {
            matchWinner = team1.getName();
            System.out.println("Winner: " + matchWinner + " by " + (team1Runs - team2Runs) + " runs");
        } else if (team2Runs > team1Runs) {
            matchWinner = team2.getName();
            System.out.println("Winner: " + matchWinner + " by wickets/balls remaining!");
        } else {
            System.out.println("The match is a TIE");
        }
    }
}