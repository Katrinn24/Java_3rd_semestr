package pract3.part1.app;

import pract3.part1.vehicles.Car;
import pract3.part1.vehicles.ElectricCar;
import pract3.part1.vehicles.Vehicle;
import pract3.part1.vehicles.ElectricVehicle;


public class TestCar {

    public static void main(String[] args) {

        Car car = new Car("BMW X5", "A123BC77", "Black", 2020,
                "Балахонова Е.Е.", "XXX-0012345678");

        ElectricCar electricCar = new ElectricCar("Tesla Model 3", "E777EE77", "Red", 2023,
                "Балахонова Е.Е.", "XXX-0099998888", 75.0);

        System.out.println("=== Исходное состояние ===");
        System.out.println(car);
        System.out.println(electricCar);

        System.out.println();
        System.out.println("=== Меняем год выпуска и владельца ===");
        car.setYear(2021);
        car.setOwnerName("Иванов И.И.");
        electricCar.setYear(2024);
        electricCar.setOwnerName("Петров П.П.");

        System.out.println(car);
        System.out.println(electricCar);

        System.out.println();
        System.out.println("=== Меняем страховой номер ===");
        car.setInsuranceNumber("YYY-1111222233");
        electricCar.setInsuranceNumber("YYY-4444555566");

        System.out.println("Страховка авто: " + car.getInsuranceNumber());
        System.out.println("Страховка электромобиля: " + electricCar.getInsuranceNumber());

        System.out.println();
        System.out.println("=== Батарея электромобиля ===");
        System.out.println("Ёмкость: " + electricCar.getBatteryCapacity() + " кВт·ч");
        electricCar.setBatteryCapacity(82.0);
        System.out.println("После замены: " + electricCar.getBatteryCapacity() + " кВт·ч");

        System.out.println();
        System.out.println("=== Один объект — два взгляда на него ===");

        Vehicle asVehicle = electricCar;
        System.out.println("Как транспортное средство: " + asVehicle.vehicleType());

        ElectricVehicle asElectric = electricCar;
        System.out.println("Как электротранспорт: " + asElectric.getBatteryCapacity() + " кВт·ч");

        System.out.println();
        System.out.println("Итог: объект один, а доступный набор методов зависит от типа ссылки.");
    }
}