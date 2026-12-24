package recursion_practice;
import java.util.Scanner;

public class Factorial {

    static int factorialOf(int num){

        int factorial;

        if(num == 1 || num == 0 ){
            return 1;
        }

        factorial = num;

        return num * factorialOf(num - 1);

    }


    public static void main (String [] args){

        Scanner baji = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = baji.nextInt();

        System.out.println("\nFactorial of " + num + " is " + factorialOf(num));

    }
    
}
