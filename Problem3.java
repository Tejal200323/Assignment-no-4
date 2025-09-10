public class Problem3 {
    public static void main(String[] args) {
        String input = "eighteen";
        try {
            int age = Integer.parseInt(input);
            System.out.println("Age = " + age);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format");
        }
    }
}
