package pract7.command;

public class RemoteControl {
    private final Command onCommand;
    private final Command offCommand;

    public RemoteControl(Command onCommand, Command offCommand) {
        this.onCommand = onCommand;
        this.offCommand = offCommand;
    }

    public void pressOn() {
        onCommand.execute();
    }

    public void pressOff() {
        offCommand.execute();
    }
}
