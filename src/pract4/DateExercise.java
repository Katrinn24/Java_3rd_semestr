package pract4;

import java.util.Scanner;

public class DateExercise {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter year: ");
        int year = scanner.nextInt();

        System.out.print("Enter month (1-12): ");
        int month = scanner.nextInt();

        try {
            if (month < 1 || month > 12) {
                throw new IllegalArgumentException(
                        "Invalid month!"
                );
            }

            boolean leapYear =
                    (year % 400 == 0) ||
                            (year % 4 == 0 && year % 100 != 0);

            int[] days = {
                    31, 28, 31, 30, 31, 30,
                    31, 31, 30, 31, 30, 31
            };

            if (leapYear) {
                days[1] = 29;
            }

            System.out.println(
                    "Days in month: " + days[month - 1]
            );

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
