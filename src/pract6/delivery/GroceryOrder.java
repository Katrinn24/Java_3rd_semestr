package pract6.delivery;

public class GroceryOrder implements Order {
    @Override
    public void deliver() {
        System.out.println("Доставляем заказ с продуктами.");
    }
}
