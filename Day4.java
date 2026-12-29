import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
class StringOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        Pattern p1 = Pattern.compile("[0-9]+");
        Matcher m1 = p1.matcher(s);
        System.out.println(m1.matches());
        Pattern p2 = Pattern.compile("[a-zA-Z]+");
        Matcher m2 = p2.matcher(s);
        System.out.println(m2.matches());
        Pattern p3 = Pattern.compile("\\d");
        Matcher m3 = p3.matcher(s);
        int digits = 0;
        while (m3.find()) {
            digits++;
        }
        System.out.println(digits);
        Pattern p4 = Pattern.compile("[^a-zA-Z0-9\\s]");
        Matcher m4 = p4.matcher(s);
        int special = 0;
        while (m4.find()) {
            special++;
        }
        System.out.println(special);
        Pattern p5 = Pattern.compile("[6-9][0-9]{9}");
        Matcher m5 = p5.matcher(s);
        System.out.println(m5.matches());
        Pattern p6 = Pattern.compile("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}");
        Matcher m6 = p6.matcher(s);
        System.out.println(m6.matches());
    }
}
