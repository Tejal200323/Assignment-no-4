public class Problem9 {
    public static void validateMarks(int marks) {
        if (marks < 0 || marks > 100) throw new IllegalArgumentException("Invalid marks");
        System.out.println("Marks valid: " + marks);
    }
    public static void main(String[] args) {
        try {
            validateMarks(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid marks");
        }
    }
}
