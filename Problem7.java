import java.io.*;
public class Problem7 {
    public static void readStudentList(String filename) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(filename));
            br.readLine();
            br.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        } catch (IOException e) {
            System.out.println("IO Error");
        }
    }
    public static void main(String[] args) {
        readStudentList("student_list.txt");
    }
}
