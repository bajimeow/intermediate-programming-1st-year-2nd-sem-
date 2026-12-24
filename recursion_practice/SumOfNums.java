package recursion_practice;
import java.util.Scanner;

public class SumOfNums {

    static int sumNums(int num){

        if (num == 0){
            return 0;
        }

        return num + sumNums(num - 1);   
    }


    public static void main (String [] args){

        Scanner baji  = new Scanner (System.in);

        System.out.print("Enter a number: ");
        int num = baji.nextInt();

        System.out.println(sumNums(num));


    }
    
}
