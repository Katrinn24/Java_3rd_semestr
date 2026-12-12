package pract7.command;

public class AirConditioner implements Appliance {
    private boolean on;

    @Override
    public void turnOn() {
        System.out.println(on ? "Кондиционер уже включён." : "Кондиционер включён.");
        on = true;
    }

    @Override
    public void turnOff() {
        System.out.println(on ? "Кондиционер выключен." : "Кондиционер уже выключен.");
        on = false;
    }
}
