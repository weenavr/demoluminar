package practise;

import java.util.Scanner;

public class CountOfNumbers {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int positive = 0;
        int negative = 0;
        int zero = 0;

        char choice;

        do {

            System.out.println("Enter a number:");
            int num = sc.nextInt();

            if (num > 0) {

                positive++;

            } else if (num < 0) {

                negative++;

            } else {

                zero++;
            }

            System.out.println("Do you want to continue? (Y/N)");
            choice = sc.next().charAt(0);

        } while (choice == 'Y' || choice == 'y');

        System.out.println("Positive numbers count: " + positive);
        System.out.println("Negative numbers count: " + negative);
        System.out.println("Zeros count: " + zero);

        sc.close();
    }
}
