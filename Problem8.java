public class Problem8 {
    public static void processPayment(boolean succeed) {
        try {
            if (!succeed) throw new RuntimeException("Payment failed");
            System.out.println("Payment processed successfully");
        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
        } finally {
            System.out.println("Cleanup done");
        }
    }
    public static void main(String[] args) {
        processPayment(false);
    }
}
