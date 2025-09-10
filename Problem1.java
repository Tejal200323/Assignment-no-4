public class Problem1 {
    public static void splitBonus(double bonus, int employees) {
        try {
            if (employees == 0) throw new ArithmeticException("Division by zero");
            double share = bonus / employees;
            System.out.println("Each employee gets: " + share);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero not allowed");
        }
    }
    public static void main(String[] args) {
        splitBonus(10000, 0);
    }
}
