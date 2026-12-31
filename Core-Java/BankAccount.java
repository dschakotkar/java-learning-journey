 

import java.util.Scanner;

public class BankAccount {

    /**
     * @param args
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Bank Acount No (10) Digit:");
        long  a = sc.nextLong();
        sc.nextLine();
 
        System.out.println("Enter Name of Account Holder: ");
        String b = sc.nextLine();

        System.out.println("Enter Balance present : ");
        Double c = sc.nextDouble();


        //System.out.println("Enter your salary:");
        //double salary = sc.nextDouble();

        System.out.println("NAME:"+ b);
        System.out.println("\n Account NO: " + a);
        System.out.println("\nBank Balance: " + c);
        //.out.println("\nDivision: " + (b*a));

        sc.close();
    }
}