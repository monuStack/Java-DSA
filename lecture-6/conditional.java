// Conditional statement

import java.util.*;

public class conditional {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // topic - if-else
        /*
         * Question 1 : Write a Java program to get a number from the user and print
         * whether it is
         * positive or negative.
         */
        // System.out.println("Enter a number : ");
        // int a = sc.nextInt();
        // if (a < 0) {
        // System.out.println("negative Number");
        // } else {
        // System.out.println("positive Number");
        // }

        /*
         * Question 2 : it prints You have a fever if
         * your temperature
         * is above 100 and otherwise prints You don't have a fever.
         */
        // System.out.println("your body tem : ");
        // float tem = sc.nextFloat();
        // if(tem>=100){
        // System.out.println("You have fever");
        // }else{
        // System.out.println("You don't have fever");
        // }

        // topic - switch case

        /*
         * Question 1 : Write a Java program to input week number(1-7) and print day of
         * week name
         * using switch case.
         */

        // System.out.println("Enter week number");
        // int weekNumber = sc.nextInt();
        // switch (weekNumber) {
        // case 1: System.out.println("Sunday");
        // break;
        // case 2: System.out.println("Monday");
        // break;
        // case 3: System.out.println("Tuesday");
        // break;
        // case 4: System.out.println("Wednesday");
        // break;
        // case 5: System.out.println("Thursday");
        // break;
        // case 6: System.out.println("Friday");
        // break;
        // case 7: System.out.println("Saturday");
        // break;

        // default: System.out.println("Please enter vaild day , EX : (1 - 7)");
        // break;
        // }

        // topic ternory operator
        /* Question 1 : What will be the value of x & y in the following program: */

        // int a = 63, b = 36;
        // boolean x = (a < b) ? true : false;
        // //output = false
        // int y = (a > b) ? a : b;
        // //output = 63

        /*
         * Question 5 : Write a Java program that takes a year from the user and print
         * whether that
         * year is a leap year or not
         */

        // topic if-elif-else
        /*
         * Question 5 : Write a Java program that takes a year from the user and print
         * whether that
         * year is a leap year or not
         */

        System.out.println("Enter year");
        int year = sc.nextInt();
        if (year % 400 == 0) {
            System.out.println("Leap Year");

        } else if (year % 100 == 0) {
            System.out.println("Not a Leap Year");

        } else if (year % 4 == 0) {
            System.out.println("Leap Year");

        } else {
            System.out.println("Not a Leap Year");
        }

    }

}
