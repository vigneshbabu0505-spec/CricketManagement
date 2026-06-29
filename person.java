public class person{
    private String name;
    private int age;
    private int jerseyNumber;
    private int runScored;
    private int wicketTaken;
    private String role;

    public person(int age, int jerseyNumber, String name, String role, int runScored, int wicketTaken) {
        this.age = age;
        this.jerseyNumber = jerseyNumber;
        this.name = name;
        this.role = role;
        this.runScored = runScored;
        this.wicketTaken = wicketTaken;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getJerseyNumber() {
        return jerseyNumber;
    }

    public int getRunScored() {
        return runScored;
    }

    public int getWicketTaken() {
        return wicketTaken;
    }

    public String getRole() {
        return role;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setJerseyNumber(int jerseyNumber) {
        this.jerseyNumber = jerseyNumber;
    }

    public void setRunScored(int runScored) {
        this.runScored = runScored;
    }

    public void setWicketTaken(int wicketTaken) {
        this.wicketTaken = wicketTaken;
    }

    public void setRole(String role) {
        this.role = role;
    }
    public void display(){
        System.out.println(" ");
        System.out.println("player name   :"+this.name);
        System.out.println("age           :"+this.age);
        System.out.println("jersey Number :"+this.jerseyNumber);
        System.out.println("run scored    :"+this.runScored);
        System.out.println("wicket taken  :"+this.wicketTaken);
        System.out.println("role          :"+role);
    }   
}