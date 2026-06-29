public class T20Format extends MatchFormat {
    public T20Format() {
        super("T20 International", 20);
    }

    @Override
    public void displayFormatRules() {
        System.out.println("Format: T20 ");
    }
}
class ODIFormat extends MatchFormat {
    public ODIFormat() {
        super("One Day International", 50);
    }

    @Override
    public void displayFormatRules() {
        System.out.println("Format: ODI ");
    }
}