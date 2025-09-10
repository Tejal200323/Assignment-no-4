class AgeNotValidException extends Exception {
    public AgeNotValidException(String msg) { super(msg); }
}
public class Problem6 {
    public static void validateAge(int age) throws AgeNotValidException {
        if (age < 18) throw new AgeNotValidException("Age must be ≥ 18");
        System.out.println("Age valid");
    }
    public static void main(String[] args) {
        try {
            validateAge(16);
        } catch (AgeNotValidException e) {
            System.out.println("AgeNotValidException: " + e.getMessage());
        }
    }
}
