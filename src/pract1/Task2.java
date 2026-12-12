package pract1;

import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        final double ROUBLES_PER_YUAN = 11.91;
        Scanner input = new Scanner(System.in);

        System.out.print("Введите количество юаней: ");
        int yuan = input.nextInt();

        double roubles = ROUBLES_PER_YUAN * yuan;
        int lastTwo;
        int digit;
        String ending;

        lastTwo = yuan % 100;
        digit = yuan % 10;

        if (lastTwo >= 11 && lastTwo <= 14) {
            ending = "юаней";
        } else if (digit == 1) {
            ending = "юань";
        } else if (digit >= 2 && digit <= 4) {
            ending = "юаня";
        } else {
            ending = "юаней";
        }
        System.out.printf("%d %s = %.2f руб.%n", yuan, ending, roubles);
    }
}

