package patterns.decorator;

public class Sugar implements Drink{
    private Drink drink;

    public Sugar (Drink drink) {
        this.drink = drink;
    }

    @Override
    public String getDescription() {
        return drink.getDescription() + " + сахар";
    }
}
