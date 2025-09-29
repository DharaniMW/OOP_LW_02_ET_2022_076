package LW_02;

import java.util.Scanner;

public class Q2 {
    public static int countDigits(int number) {
        if (number == 0) {
            return 1;
        }
        int num = Math.abs(number);
        int count = 0;

        while (num > 0) {
            num = num/10;
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int input;

        System.out.println("Enter integers to count their digits (Enter negative to stop) ");

        while (true) {
            System.out.print("Enter a number: ");
            input = scanner.nextInt();

            if (input < 0) {
                System.out.println("Program Terminated.");
                break;
            }
            int digitCount = countDigits(input);
            System.out.println(input + " has " +digitCount+ " digits.");
        }
        scanner.close();
    }
}
