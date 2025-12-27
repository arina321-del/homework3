package patterns.strategy;

public class Strategy {
    public static void main(String[] args) {

        Travel traveler = new Travel();

        traveler.setStrategy(new Walk());
        traveler.go();

        traveler.setStrategy(new Bus());
        traveler.go();

        traveler.setStrategy(new Taxi());
        traveler.go();
    }
}
