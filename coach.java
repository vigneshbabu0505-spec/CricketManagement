public class coach extends person{
    private int experience;

    public coach(int age, int jerseyNumber, String name, String role, int runScored, int wicketTaken,int experience){
        super(age,jerseyNumber,name,role,runScored,wicketTaken);
        this.experience = experience;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }
    @Override
    public void display(){
        super.display();
        System.out.println("Experience     : " + this.experience);
    }
    
}
