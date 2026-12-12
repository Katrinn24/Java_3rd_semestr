package pract3.bikeproject;

public class BikeDriver {

    public static void main(String[] args) {

        RoadBike bike1 = new RoadBike();
        RoadBike bike2 = new RoadBike("drop", "tourer", "semi-grip", "comfort", 14, 25, 18);
        MountainBike bike3 = new MountainBike();
        Bike bike4 = new Bike("flat", "city", "all-road", "soft", 7);

        bike1.printDescription();
        bike2.printDescription();
        bike3.printDescription();
        bike4.printDescription();

        System.out.println("\n=== Post height update ===");
        System.out.println("bike1 post height before: " + bike1.getPostHeight());
        bike1.setPostHeight(20);
        System.out.println("bike1 post height after: " + bike1.getPostHeight());

        bike1.printDescription();
    }
}
