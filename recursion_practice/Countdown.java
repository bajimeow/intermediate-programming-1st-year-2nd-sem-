package recursion_practice;
import java.util.Scanner;

public class Countdown {

    static int countDown(int num){
        int count;
        
        if (num == 0){
            return 0;
        }

        count = num;
        System.out.println(count);
        return count + countDown(num - 1);

    }


    public static void main (String [] args){

        Scanner baji = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = baji.nextInt();

        countDown(num);


    }
    
}
