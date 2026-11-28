package basics;

import java.util.Scanner;

public class StdManagement2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter student Name: ");
        String a =sc.nextLine();
        System.out.println("Enter student Roll: ");
        int b = sc.nextInt();
        System.out.println("Enter student percentage:");
        double c = sc.nextDouble();
        System.out.println("--- Student Result ---");
        System.out.println("Name = " + a);
        System.out.println("Roll = " + b);
        System.out.println("Percentage = " + c);
        if(c>=40) {
            System.out.println("Pass");
        }
        else{
            System.out.println("Fail");
        }


    }
}
