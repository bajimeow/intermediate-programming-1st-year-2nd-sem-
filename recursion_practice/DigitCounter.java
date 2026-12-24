package recursion_practice;
import java.util.Scanner;

public class DigitCounter {

    static int timesShowed (long num, int dig){
        int times = 0;
        if (dig >= 0 && dig <= 9){
            if (num % 10 == dig){
                times++;   
            }

            if (num == 0){
                return 0;
            }
        }

        else {
            System.out.println("Invalid digit, type only from 0 to 9.");
        }

        return times + timesShowed (num / 10, dig);
    }



    public static void main (String [] args){

        Scanner baji = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        long num = baji.nextLong();
        baji.nextLine();

        System.out.print("\nEnter the digit you want to count how many times it showed: ");
        int dig = baji.nextInt();

        System.out.println("\nDigit " + dig + " appeared " + timesShowed(num, dig) + " times.");


    }
    
}
