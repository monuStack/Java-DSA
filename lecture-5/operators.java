// lecture -5  operators in java

import java.util.*;

public interface operators {

    public static void main(String[] args) {
        // type of operators
        // 1. arthimetic operator (+,-,*,/,%)
        // 2. relational operator (<,>,==,>=,<=,!=)
        // 3. logical operator
        // 4. assigment operator

        // Example of arthimetic operator (+,-,*,/,%)

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter integer a : ");
        int a = sc.nextInt();
        System.out.println("Enter integer b : ");
        int b = sc.nextInt();
        System.out.println("Enter integer c : ");
        int c = sc.nextInt();

        // // arthimetic operations
        // int sum = a + b;
        // int sub = a - b;
        // int mul = a * b;
        // int dev = a / b;
        // int rem = a % b;

        // System.out.println("sum : " + sum);
        // System.out.println("Subs : " + sub);
        // System.out.println("mult : " + mul);
        // System.out.println("devi : " + dev);
        // System.out.println("rem: " + rem);

        // 2. Example of relational operator (<,>,==,>=,<=,!=) always return true/false

        // boolean grater = a > b;
        // boolean less = a < b;
        // boolean lessequal = a <= b;
        // boolean graterequl = a >= b;
        // boolean equal = a == b;
        // boolean notequal = a != b;

        // System.out.println("a>b : " + grater);
        // System.out.println("a<b : " + less);
        // System.out.println("a<=b : " + lessequal);
        // System.out.println("a>=b : " + graterequl);
        // System.out.println("a==b : " + equal);
        // System.out.println("a!=b : " + notequal);

        // // 3. Example of logical operator (&&,||,!) return only boolean value
        // true/false
        /*
         * (AND &&) operator
         * return true , when both condition retun true ,cotherwise always return false
         */
        // boolean val = (a>b)&&(b>c);
        // System.out.println("&& AND operator answer : "+ val);

        /*
         * (Or ||) operator
         * return true ,when atleast one condition retun true ,otherwise always return
         * false
         */
        // boolean val = (a > b) || (b > c);
        // System.out.println("|| OR operator answer : " + val);

        /*
         * (! NOT) operator
         * return false if condition return true and if condition return false it return
         * true.
         */
        // boolean val = !(a > b);
        // System.out.println("! Not operator answer : " + val);



        // // 4. Example of Assigment operator (= ,+= , -= ,*= , /=)
        
        int d = 4;
        d+=a; //its means d = d+a 
        System.out.println("d is : " + d);
    }

}
