public class Problem12 {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Please read - Do not disturb");
        int idx = sb.indexOf("- Do not disturb");
        if (idx != -1) sb.delete(idx, idx + "- Do not disturb".length());
        System.out.println(sb.toString());
    }
}
