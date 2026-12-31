import java.util.Scanner;

public class Calculation {

    /**
     * @param args
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter integer 1:");
        int  a = sc.nextInt();
 
        System.out.println("Enter integer 2:");
        int b = sc.nextInt();

        //System.out.println("Enter your salary:");
        //double salary = sc.nextDouble();

        System.out.println((a+b));
        //System.out.println("\nSbstration: " + (a-b));
        //System.out.println("\nMultiplication: " + (a*b));
        //.out.println("\nDivision: " + (b*a));

        sc.close();
    }
}