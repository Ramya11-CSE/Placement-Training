import java.util.Scanner;
class Alphabet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
       /* if((ch>='a' && ch<='z')|| (ch>='A' && ch<='Z')) {
            System.out.println("Alphabet");
        } 
        else {
            System.out.println("Not an Alphabet");
        }*/
       /*if(Character.isLetter(ch)) {
        System.out.println("Alphabet");
       }
       else {
        System.out.println("Not an Alphabet");
       } */
      /*if((ch>='a'&& ch<='z') || (ch>='A' && ch<='Z')) {
        System.out.println("Alphabet");
      }
      else if(ch>='0' && ch<='9') {
        System.out.println("Numbers");
      }
      else {
        System.out.println("Special Characters");
      }*/
     if(Character.isLetter(ch)) {
        System.out.println("Alphabet");
     }
     else if(Character.isDigit(ch)) {
        System.out.println("Numbers");
     }
     else {
        System.out.println("Special Characters");
     }
    }
}