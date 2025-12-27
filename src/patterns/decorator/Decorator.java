package patterns.decorator;

public class Decorator {
    public static void main(String[] args) {
        Drink drink = new Coffee();
        drink = new Sugar(drink);

        System.out.println(drink.getDescription());
    }
}
