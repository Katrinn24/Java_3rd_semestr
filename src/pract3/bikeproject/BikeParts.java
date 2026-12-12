package pract3.bikeproject;

public interface BikeParts {

    String MAKE = "Oracle Cycles";

    void setHandleBars(String newValue);
    void setFrame(String newValue);
    void setTyres(String newValue);
    void setSeatType(String newValue);
    void setNumGears(int newValue);

    String getHandleBars();
    String getFrame();
    String getTyres();
    String getSeatType();
    int getNumGears();

    void printDescription();
}
