public class Problem5 {
    public static void main(String[] args) {
        int quantity = 0;
        int productIndex = 5;
        double[] prices = {299.99, 499.99, 199.99};
        try {
            if (quantity == 0) throw new ArithmeticException();
            double total = quantity * prices[productIndex];
            System.out.println("Total = " + total);
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception caught");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Exception");
        }
    }
}
