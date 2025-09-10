public class Problem11 {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Exam postponed");
        int idx = sb.indexOf("postponed");
        if (idx != -1) {
            sb.replace(idx, idx + "postponed".length(), "rescheduled");
        }
        System.out.println(sb.toString());
    }
}
