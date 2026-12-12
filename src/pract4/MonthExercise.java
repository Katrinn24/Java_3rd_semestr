package pract4;

import java.util.Scanner;

public class MonthExercise {

    public static void main(String[] args) {

        String[] months = {
                "January", "February", "March",
                "April", "May", "June",
                "July", "August", "September",
                "October", "November", "December"
        };

        int[] dom = {
                31, 28, 31, 30, 31, 30,
                31, 31, 30, 31, 30, 31
        };

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter month number (1-12): ");
        int number = scanner.nextInt();

        try {
            System.out.println(months[number - 1]);
            System.out.println(dom[number - 1] + " days");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid month number!");
        }
    }
}
