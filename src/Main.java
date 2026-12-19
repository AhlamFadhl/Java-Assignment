import javaAssignment.NumberAnalyzer;

import java.util.Scanner;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    //App that allows the user to perform different operations from Menu
    //Operations in NumberAnalyzer Class
    public static void main(String[] args) {

        //Group1
        //Step1
        // System.out.println("--- Testing Method 1 ---");
        // NumberAnalyzer.printNumbersDescending();

        //Step2
        // System.out.println("--- Testing Method 2 ---");
        // NumberAnalyzer.printEvenOrOdd();

        //Step3
        // System.out.println("--- Testing Method 3 ---");
        // int testNumber = -3;
        // String numberType= NumberAnalyzer.checkNumberType(testNumber);
        // System.out.println(testNumber+" is type : "+numberType);

        //Step4
        // System.out.println("--- Testing Method 4 ---");
        // int num1=10;
        // int num2=20;
        // int result= NumberAnalyzer.calculateSum(num1,num2);
        // System.out.println("Sum of "+num1+" + "+num2+" = "+result);


        //Group2
        //Menu
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        do {

            System.out.println("=========================");
            System.out.println("Number Analyzer Menu");
            System.out.println("=========================");
            System.out.println("1 - Print Numbers 10 to 1");
            System.out.println("2 - Print Even/Odd Report");
            System.out.println("3 - Check Number Type");
            System.out.println("4 - Calculate Sum Between Two Numbers");
            System.out.println("5 - Exit");
            System.out.println("=========================");
            System.out.print("Enter your choice: ");
            String input = scanner.nextLine().trim();
            try {
                choice = Integer.parseInt(input);
            } catch (Exception e) {
                choice=0;
            }
            switch (choice){
                case 1:
                    NumberAnalyzer.printNumbersDescending();
                    break;

                case 2:
                    NumberAnalyzer.printEvenOrOdd();
                    break;

                case 3:
                    System.out.print("Enter a number: ");
                    try {
                        int testNumber2 = Integer.parseInt(scanner.nextLine());
                        String numberType2 = NumberAnalyzer.checkNumberType(testNumber2);
                        System.out.println(testNumber2 + " is type : " + numberType2);
                    }catch (Exception e){
                        System.out.println("Input Not Allowed");
                    }
                    break;

                case 4:
                    try {
                        System.out.print("Enter a First number: ");
                        int number1 = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter a Second number: ");
                        int number2 = Integer.parseInt(scanner.nextLine());
                        int result2 = NumberAnalyzer.calculateSum(number1, number2);
                        System.out.println("Sum of " + number1 + " + " + number2 + " = " + result2);
                    }catch (Exception e){
                        System.out.println("Input Not Allowed");
                    }
                    break;

                case 5:
                    System.out.println("Exist..");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        }
            while (choice!=5) ;

    }
}