public class Problem24 {
    public static void main(String[] args) {
        Integer boxed = Integer.valueOf(25);
        int primitive = boxed.intValue(); // unboxing
        System.out.println("int value: " + primitive);
    }
}
