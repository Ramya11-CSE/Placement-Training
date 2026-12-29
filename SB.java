import java.util.*;
import java.util.regex.*;
class SB {
    public static void main(String[] args) {
        /*Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        StringBuilder sb = new StringBuilder(s);
        System.out.println(sb.append("world"));
        System.out.println(sb.insert(5, " "));
        System.out.println(sb.replace(6,'W'));
        System.out.println(sb.reverse());
        System.out.println(sb.delete(5,11));
        System.out.println(sb.deletecharAt(2));
        System.out.println(sb.charAt(3));
        System.out.println(sb.setCharAt(2,'W'));
        System.out.println(sb.length());
        System.out.println(sb.capacity());
        System.out.println(sb.ensureCapacity(50));
        s=sb.toString();
        System.out.println(s);
        System.out.println(sb);

        // 1. Append
        System.out.println(sb.append("world"));

        // 2. Insert
        System.out.println(sb.insert(5, " "));

        // 3. Replace
        System.out.println(sb.replace(6, 7, "W"));

        // 4. Reverse
        System.out.println(sb.reverse());

        // 5. Delete
        System.out.println(sb.delete(5, 11));

        // 6. Delete character
        System.out.println(sb.deleteCharAt(2));

        // 7. Character at index
        System.out.println(sb.charAt(3));

        // 8. Set character
        sb.setCharAt(2, 'W');
        System.out.println(sb);

        // 9. Length
        System.out.println(sb.length());

        // 10. Capacity
        System.out.println(sb.capacity());

        // 11. Ensure capacity
        sb.ensureCapacity(50);
        System.out.println(sb.capacity());

        // 12. Convert StringBuilder to String
        s = sb.toString();
        System.out.println(s);

        // 13. Print StringBuilder
        System.out.println(sb);
        String result = " ";
        for(int i=0; i<s.length(); i++) {
            char ch = s.charAt(i);
            if(ch>='a' && ch<='z') {
                ch = (char)(ch-32);
            }
            else if(ch>='A' && ch<='Z') {
                ch = (char)(ch+32);
            }
            result = result+ch;
        }
        System.out.println(result);
        String[] d = s.split(" ");
        System.out.println(d.length);  

        String s1 = sc.nextLine();
        String s2 = sc.nextLine();

        String s3 = s1 + s1;

        if (s1.length() == s2.length() && s3.contains(s2)) {
            System.out.println(true);
        } else {
            System.out.println(false);
        }
    }
}
        String s1 = sc.nextLine();
        String s2 = s1+s1;
        System.out.println(s2.contains(s1));
        Pattern p = Pattern.compile("[0-9]+");
        Matcher m =p.matcher("Ramya1110Santhi");
        while(m.find()) {
            System.out.println(m.group());
        }
       String s = "9095154142";
       boolean b = s.matches("^[6-9]\\d{9}$");
       System.out.println(b);*/
       String s = "text123@";
       Pattern p = Pattern.compile("\\d");
       Matcher m = p.matcher(s);
       int c=0;
       while(m.find()) {
        c++;
       }
       System.out.print(c);


    }
}
