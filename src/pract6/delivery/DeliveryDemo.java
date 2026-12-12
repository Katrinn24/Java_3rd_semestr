package pract6.delivery;

public class DeliveryDemo {
    public static void main(String[] args) {
        DeliveryService pizzaDelivery = new PizzaDelivery();
        DeliveryService groceryDelivery = new GroceryDelivery();

        pizzaDelivery.deliver();
        groceryDelivery.deliver();
    }
}
