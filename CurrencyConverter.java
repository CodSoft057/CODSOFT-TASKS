import java.util.HashMap;
import java.util.Scanner;

public class CurrencyConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Simulated exchange rates (base: USD)
        HashMap<String, Double> rates = new HashMap<>();

        rates.put("USD", 1.0);
        rates.put("INR", 83.0);
        rates.put("EUR", 0.92);
        rates.put("GBP", 0.78);
        rates.put("JPY", 150.0);

        System.out.println("====================================");
        System.out.println("      CURRENCY CONVERTER APP");
        System.out.println("====================================");

        // Base currency
        System.out.print("Enter base currency (USD/INR/EUR/GBP/JPY): ");
        String base = sc.next().toUpperCase();

        // Target currency
        System.out.print("Enter target currency (USD/INR/EUR/GBP/JPY): ");
        String target = sc.next().toUpperCase();

        // Amount input
        System.out.print("Enter amount to convert: ");
        double amount = sc.nextDouble();

        // Validation
        if (!rates.containsKey(base) || !rates.containsKey(target)) {
            System.out.println("❌ Invalid currency code!");
        } else {

            // Conversion logic
            double baseToUSD = amount / rates.get(base);
            double converted = baseToUSD * rates.get(target);

            System.out.println("\n========== RESULT ==========");
            System.out.println(amount + " " + base + " = " + converted + " " + target);
            System.out.println("============================");
        }

        sc.close();
    }
}