package pract6.delivery;

public class GroceryDelivery extends DeliveryService {
    @Override
    public Order createOrder() {
        return new GroceryOrder();
    }
}
