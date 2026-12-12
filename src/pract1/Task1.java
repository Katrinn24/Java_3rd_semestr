package pract1;

import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        final double ROUBLES_PER_YUAN = 11.91;

        Scanner input = new Scanner(System.in);
        System.out.print("Введите количество юаней: ");

        int yuan = input.nextInt();

        double roubles = ROUBLES_PER_YUAN * yuan;

        System.out.printf("%d юаней = %.2f руб.%n", yuan, roubles);
    }
}
