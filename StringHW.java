import java.util.*;
class StringPrograms {
    // 8. Count frequency of each character
    static void frequency(String str) {

        for (int i = 0; i < str.length(); i++) {

            int count = 0;
            boolean found = false;

            for (int j = 0; j < i; j++) {
                if (str.charAt(i) == str.charAt(j)) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                for (int j = 0; j < str.length(); j++) {
                    if (str.charAt(i) == str.charAt(j)) {
                        count++;
                    }
                }

                System.out.println(str.charAt(i) + " = " + count);
            }
        }
    }

    // 9. Convert vowels to $
    static void vowels(String str) {

        str = str.replaceAll("[aeiouAEIOU]", "\\$");

        System.out.println(str);
    }

    // 10. Convert consonants to #
    static void consonants(String str) {

        String result = "";

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (Character.isLetter(ch)) {

                if ("aeiouAEIOU".indexOf(ch) == -1) {
                    result = result + "#";
                } else {
                    result = result + ch;
                }

            } else {
                result = result + ch;
            }
        }

        System.out.println(result);
    }

    // 11. Count alphabets, numbers and special characters
    static void countCharacters(String str) {

        int alphabets = 0;
        int numbers = 0;
        int special = 0;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (Character.isLetter(ch)) {
                alphabets++;
            } else if (Character.isDigit(ch)) {
                numbers++;
            } else if (!Character.isWhitespace(ch)) {
                special++;
            }
        }

        System.out.println("Alphabets: " + alphabets);
        System.out.println("Numbers: " + numbers);
        System.out.println("Specials: " + special);
    }

    // 12. Remove duplicate characters
    static void removeDuplicates(String str) {

        String result = "";

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (result.indexOf(ch) == -1) {
                result = result + ch;
            }
        }

        System.out.println(result);
    }

    // 13. Identify substring
    static void identifySubstring(String str, String sub) {

        if (str.contains(sub)) {
            System.out.println("Substring found");
        } else {
            System.out.println("Substring not found");
        }
    }

    // 14. Check Anagram
    static void anagram(String str1, String str2) {

        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();

        if (str1.length() != str2.length()) {
            System.out.println("Not Anagram");
            return;
        }

        boolean flag = true;

        for (int i = 0; i < str1.length(); i++) {

            char ch = str1.charAt(i);

            int count1 = 0;
            int count2 = 0;

            for (int j = 0; j < str1.length(); j++) {

                if (str1.charAt(j) == ch) {
                    count1++;
                }

                if (str2.charAt(j) == ch) {
                    count2++;
                }
            }

            if (count1 != count2) {
                flag = false;
                break;
            }
        }

        if (flag) {
            System.out.println("Anagram");
        } else {
            System.out.println("Not Anagram");
        }
    }

    // 15. Check Pangram
    static void pangram(String str) {

        str = str.toLowerCase();

        boolean flag = true;

        for (char ch = 'a'; ch <= 'z'; ch++) {

            if (str.indexOf(ch) == -1) {
                flag = false;
                break;
            }
        }

        if (flag) {
            System.out.println("Pangram");
        } else {
            System.out.println("Not Pangram");
        }
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Character Frequency");
        System.out.println("2. Convert Vowels to $");
        System.out.println("3. Convert Consonants to #");
        System.out.println("4. Count Alphabets, Numbers and Specials");
        System.out.println("5. Remove Duplicate Characters");
        System.out.println("6. Identify Substring");
        System.out.println("7. Check Anagram");
        System.out.println("8. Check Pangram");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

            case 1:
                System.out.print("Enter string: ");
                String s1 = sc.nextLine();
                frequency(s1);
                break;

            case 2:
                System.out.print("Enter string: ");
                String s2 = sc.nextLine();
                vowels(s2);
                break;

            case 3:
                System.out.print("Enter string: ");
                String s3 = sc.nextLine();
                consonants(s3);
                break;

            case 4:
                System.out.print("Enter string: ");
                String s4 = sc.nextLine();
                countCharacters(s4);
                break;

            case 5:
                System.out.print("Enter string: ");
                String s5 = sc.nextLine();
                removeDuplicates(s5);
                break;

            case 6:
                System.out.print("Enter main string: ");
                String s6 = sc.nextLine();

                System.out.print("Enter substring: ");
                String sub = sc.nextLine();

                identifySubstring(s6, sub);
                break;

            case 7:
                System.out.print("Enter first string: ");
                String s7 = sc.nextLine();

                System.out.print("Enter second string: ");
                String s8 = sc.nextLine();

                anagram(s7, s8);
                break;

            case 8:
                System.out.print("Enter string: ");
                String s9 = sc.nextLine();
                pangram(s9);
                break;

            default:
                System.out.println("Invalid choice");
        }

        sc.close();
    }
}
