package pract6.delivery;

public abstract class DeliveryService {
    public abstract Order createOrder();

    public void deliver() {
        Order order = createOrder();
        order.deliver();
    }
}
