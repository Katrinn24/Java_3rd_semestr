package pract7.command;

public class TurnOnCommand implements Command {
    private final Appliance appliance;

    public TurnOnCommand(Appliance appliance) {
        this.appliance = appliance;
    }

    @Override
    public void execute() {
        appliance.turnOn();
    }
}
