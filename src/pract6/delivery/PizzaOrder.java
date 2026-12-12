package pract6.delivery;

public class PizzaOrder implements Order {
    @Override
    public void deliver() {
        System.out.println("Доставляем заказ с пиццей.");
    }
}
