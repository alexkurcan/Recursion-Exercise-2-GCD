/**
 * Name: Exercise18_02
 * Purpose: This program uses recursion and the Euclidean algorithm to compute 
 * the greatest common divisor (GCD) of two integers entered by the user.
 * Programmer: Alex Kurcan
 * Date: 01/21/2026
 */

import java.util.Scanner;

/**
 * Exercise 18.2: Compute greatest common divisor using recursion
 * 
 * The gcd(m, n) can be defined recursively as follows:
 * - If m % n is 0, gcd(m, n) is n
 * - Otherwise, gcd(m, n) is gcd(n, m % n)
 * 
 * This is the Euclidean algorithm.
 * 
 * Write a recursive method to find the GCD.
 * Prompt the user to enter two integers and display their GCD.
 */
public class Exercise18_02 {

    /**
     * Recursive GCD method using Euclidean algorithm
     *
     * Base case: if n is 0, return m
     * Recursive case: return gcd(n, m % n)
     *
     * @param m first number
     * @param n second number
     * @return greatest common divisor of m and n
     */
    public static int gcd(int m, int n) {
        // Base case: if n is 0, the GCD is m
        if (n == 0) {
            return m;
        }

        // Recursive case: call gcd with n and remainder of m/n
        return gcd(n, m % n);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Ask the user for the first integer
        System.out.print("Enter first integer: ");
        int m = input.nextInt();

        // Ask the user for the second integer
        System.out.print("Enter second integer: ");
        int n = input.nextInt();

        // Calculate GCD
        int result = gcd(m, n);

        // Display result
        System.out.println("The greatest common divisor of " + m +
                           " and " + n + " is " + result);

        input.close();
    }
}
