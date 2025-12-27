package patterns.strategy;

public class Taxi implements Move{
    @Override
    public void move() {
        System.out.println("Едем на такси");
    }
}
