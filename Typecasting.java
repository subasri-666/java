import java.util.*;
public class Typecasting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read the input as a float
        float transactionAmount = sc.nextFloat();

        // Explicit casting from float to int (Truncation occurs here)
        int truncatedAmount = (int) transactionAmount;

        // Display the results
        System.out.println("Original Float: " + transactionAmount);
        System.out.println("After Casting to Integer: " + truncatedAmount);

        sc.close();
    }
}