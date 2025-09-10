public class Problem4 {
    public static void main(String[] args) {
        int[] salaries = {5000, 6000};
        int index = 5;
        int hours = 0;
        try {
            try {
                int salary = salaries[index]; // may throw ArrayIndexOutOfBoundsException
                int wage = salary / hours; // may throw ArithmeticException
                System.out.println("Hourly wage: " + wage);
            } catch (ArithmeticException e) {
                System.out.println("Division by zero");
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index");
        }
    }
}
