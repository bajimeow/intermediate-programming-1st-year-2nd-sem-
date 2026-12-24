package recursion_practice;
import java.util.Scanner;


public class Countup {

    static void countUp(int num){
        
        if (num == 0){
            return;
        }

        countUp(num - 1);

        System.out.println(num);
    }


    public static void main(String[] args){

        Scanner baji = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = baji.nextInt();

        countUp(num);
    }
    
}
