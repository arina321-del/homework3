package patterns.strategy;

public class Travel {
    private Move strategy;

    public void setStrategy(Move strategy) {
        this.strategy = strategy;
    }

    public void go() {
        strategy.move();
    }
}
