package javaAssignment;

public class NumberAnalyzer {

    /**
     * Counts down from 10 to 1 and print each number
     */
    public static void printNumbersDescending() {
        for (int number = 10; number >= 1; number--) {
            System.out.println(number);
        }
    }

    /**
     * Prints numbers from 1 to 10 and prints whether it is "Even" or "Odd"
     */
    public static void printEvenOrOdd() {
        for (int number = 1; number <= 10; number++) {
            if (number % 2 == 0) {
                System.out.println(number + " -> Even");
            } else {
                System.out.println(number + " -> Odd");
            }
        }
    }

    /**
     * Check at number given and return its type
     * @param number the integer value to check
     * @return "Positive" if the number is greater than 0
     *         "Negative" if it is less than 0
     *         "Zero" if it equals 0
     */
    public static String checkNumberType(int number) {
        if (number > 0) {
            return "Positive";
        } else if (number < 0) {
            return "Negative";
        } else {
            return "Zero";
        }
    }

    /**
    Adds two numbers and return total
     * @param num1 the first number
     * @param num2 the second number
     * @return value of  num1+num2
     */
    public static int calculateSum(int num1, int num2) {
        return num1 + num2;
    }
}