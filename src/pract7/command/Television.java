package pract7.command;

public class Television implements Appliance {
    private boolean on;

    @Override
    public void turnOn() {
        System.out.println(on ? "Телевизор уже включён." : "Телевизор включён.");
        on = true;
    }

    @Override
    public void turnOff() {
        System.out.println(on ? "Телевизор выключен." : "Телевизор уже выключен.");
        on = false;
    }
}
