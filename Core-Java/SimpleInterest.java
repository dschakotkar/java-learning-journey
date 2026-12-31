public class SimpleInterest {
    public static void main(String[] args) {
        float principal = 200025; // Principal amount
        float rate = 5;         // Rate of interest per year
        float time = 2;         // Time in years
        // Calculate simple interest
        float si = (principal * rate * time) / 100;
        System.out.println("Simple Interest is: " + si);
    }
}
