public class player extends person{

    public player(int age, int jerseyNumber, String name, String role, int runScored, int wicketTaken){
        super(age,jerseyNumber,name,role,runScored,wicketTaken);
    }    

    public int addRuns(int run){
        if(run >= 0){
            int current = super.getRunScored();
            current += run;
            super.setRunScored(current);
            return  0;
        }
        else{
            System.err.println("Runs never be negative");
            return 1;
        }
    }
    public int addWicket(int wic){
        if(wic>=0){
            int current=getWicketTaken();
            current +=wic;
            setWicketTaken(current);
            return 0;
        }
        else{
            System.err.println("wicket never ne negative");
            return 1;
        }
    }

}