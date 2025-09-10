public class Problem2 {
    public static void main(String[] args) {
        int n = 3;
        int[] scores = {78, 90, 85};
        int accessIndex = 5;
        try {
            System.out.println("Score = " + scores[accessIndex]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index accessed");
        }
    }
}
