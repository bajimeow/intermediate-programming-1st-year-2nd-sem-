package intermediate_programming;
import java.util.Scanner;

public class gradeManagement {

    static double getAverage (double prelim, double midterm, double finalg){
        double sum = prelim + midterm + finalg;
        double average = sum / 3;
        return average;
    }

    static String getRemarks (double average){
        String remark;
        if (average > 100){
            remark = "Invalid Grade";
        } else if (average >= 90 && average <= 100) {
            remark = "Excellent";
        } else if (average >= 85 && average <= 89){
            remark = "Very Good";
        } else if (average >= 75 && average <= 84){
            remark = "Passed";
        } else {
            remark = "Failed";
        }
        return remark;
    }


    public static void main (String [] args){

        Scanner baji = new Scanner (System.in);

        System.out.print("Enter student name: ");
        String name = baji.nextLine();

        System.out.print("\nEnter prelim grade: ");
        double prelim = baji.nextDouble();

        System.out.print("Enter midterm grade: ");
        double midterm = baji.nextDouble();

        System.out.print("Enter final grade: ");
        double finalg = baji.nextDouble();

        double average = getAverage(prelim, midterm, finalg);


        System.out.println("\n\n===== STUDENT RESULT =====");
        System.out.println("Name: " + name);
        System.out.println("Average: " + average);
        System.out.println("Remarks: " + getRemarks(average));


    }
    
}
