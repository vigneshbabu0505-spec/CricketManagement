
import java.util.ArrayList;

public class Team{
    private String name;
    private coach Coach;
    private ArrayList<player> squad;

    public Team(String name,coach C){
        this.name = name;
        this.squad = new ArrayList<>();
        this.Coach=C;
    }

    public Team(String name, ArrayList<player> squad,coach C) {
        this.name = name;
        this.squad = squad;
        this.Coach=C;

    }

    public int addPlayer(player p){
        if(squad.size() <=25){
            squad.add(p);
            return 0;
        }
        else{
            System.out.println("Squad is Full");
            return 1;
        }
    }

    public int removePlayer(player p){
        if(squad.contains(p)){
            squad.remove(p);
            return 0;
        }
        else{
            System.out.println("player not found");
            return 1;
        }
    }

    public void display(){
        System.out.println("Team Name: " + this.name);
        System.out.println("Coach details");
        this.Coach.display();

        System.out.println("Team details");
        if (!squad.isEmpty()){
            for(int i=0;i<squad.size();i++){
                squad.get(i).display();
            }
        }
        else{
            System.out.println("squad is empty");
        }
    }

    public coach getCoach() {
        return Coach;
    }

    public void setCoach(coach Coach) {
        this.Coach = Coach;
    }

    public void showTeamStatistics() {
        int totalRuns = 0;
        int totalWickets = 0;
        
        for (player p : squad) {
            totalRuns += p.getRunScored();
            totalWickets += p.getWicketTaken();
        }
        
        System.out.println(" " + this.name + " ");
        System.out.println("Total Squad Runs: " + totalRuns);
        System.out.println("Total Squad Wickets: " + totalWickets);
    }

    public String getName() {
        return this.name;
    }
}