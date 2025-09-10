public class Problem17 {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("CDAC Kharghar 2024");
        int idx = sb.indexOf("2024");
        if (idx != -1) sb.delete(idx, idx + "2024".length());
        System.out.println(sb.toString().trim());
    }
}
