package patterns.strategy;

public class Bus implements Move{
    @Override
    public void move() {
        System.out.println("Едем на автобусе");
    }
}
