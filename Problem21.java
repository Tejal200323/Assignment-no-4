public class Problem21 {
    public static void process() {
        try {
            throw new RuntimeException("Invalid input");
        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
        } finally {
            System.out.println("Data processing completed");
        }
    }
    public static void main(String[] args) {
        process();
    }
}
