package pract7.bridge;

public enum ConsoleColor implements DrawAPI {
    RED("красный", 31),
    GREEN("зелёный", 32);

    private static final String RESET = "\u001B[0m";

    private final String label;
    private final String ansiCode;

    ConsoleColor(String label, int colorCode) {
        this.label = label;
        this.ansiCode = "\u001B[" + colorCode + "m";
    }

    @Override
    public void draw(String shapeName, String[] outline) {
        System.out.println(shapeName + " (" + label + ")");
        for (String line : outline) {
            System.out.println(ansiCode + line + RESET);
        }
        System.out.println();
    }
}
