package patterns.strategy;

public class Walk implements Move{
    @Override
    public void move() {
        System.out.println("Идём пешком");
    }
}
