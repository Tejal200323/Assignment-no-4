public class Problem19 {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Old Notice");
        int idx = sb.indexOf("Old");
        if (idx != -1) sb.replace(idx, idx + "Old".length(), "Updated");
        System.out.println(sb.toString());
    }
}
