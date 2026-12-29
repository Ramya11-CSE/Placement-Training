
import java.util.*;

class Main {

    static Scanner sc = new Scanner(System.in);

    // 1. Print digits in reverse order
    static void printReverseDigits(int n) {
        while(n > 0) {
            System.out.print(n % 10 + " ");
            n = n / 10;
        }
        System.out.println();
    }

    // 2. Count digits
    static void countDigits(int n) {
        int count = 0;
        if(n == 0) count = 1;

        while(n > 0) {
            count++;
            n = n / 10;
        }
        System.out.println(count);
    }

    // 3. Sum of digits
    static void sumDigits(int n) {
        int sum = 0;
        while(n > 0) {
            sum = sum + n % 10;
            n = n / 10;
        }
        System.out.println(sum);
    }

    // 4. Product of digits
    static void productDigits(int n) {
        int product = 1;
        if(n == 0) product = 0;

        while(n > 0) {
            product = product * (n % 10);
            n = n / 10;
        }
        System.out.println(product);
    }

    // 5. Sum of factorial of digits
    static void factorialSum(int n) {
        int sum = 0;

        while(n > 0) {
            int rem = n % 10;
            int fact = 1;

            for(int i = 1; i <= rem; i++) {
                fact = fact * i;
            }

            sum = sum + fact;
            n = n / 10;
        }
        System.out.println(sum);
    }

    // 6. Reverse number
    static void reverseNumber(int n) {
        int rev = 0;

        while(n > 0) {
            rev = rev * 10 + n % 10;
            n = n / 10;
        }
        System.out.println(rev);
    }

    // 7. Count odd and even digits
    static void oddEvenCount(int n) {
        int odd = 0, even = 0;

        while(n > 0) {
            int rem = n % 10;

            if(rem % 2 == 0)
                even++;
            else
                odd++;

            n = n / 10;
        }

        System.out.println("Odd = " + odd);
        System.out.println("Even = " + even);
    }

    // 8. Identify prime digits
    static void primeDigits(int n) {
        boolean[] found = new boolean[10];

        while(n > 0) {
            int rem = n % 10;

            if(rem == 2 || rem == 3 ||
               rem == 5 || rem == 7) {
                found[rem] = true;
            }
            n = n / 10;
        }

        for(int i = 2; i <= 7; i++) {
            if(found[i])
                System.out.print(i + " ");
        }
        System.out.println();
    }

    // 9. Palindrome number
    static void palindrome(int n) {
        int original = n, rev = 0;

        while(n > 0) {
            rev = rev * 10 + n % 10;
            n = n / 10;
        }

        if(original == rev)
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }

    // 10. Armstrong number
    static void armstrong(int n) {
        int original = n, temp = n;
        int count = 0, sum = 0;

        while(temp > 0) {
            count++;
            temp = temp / 10;
        }

        if(n == 0) count = 1;

        temp = n;

        while(temp > 0) {
            int rem = temp % 10;
            sum = sum + (int)Math.pow(rem, count);
            temp = temp / 10;
        }

        if(sum == original)
            System.out.println("Armstrong");
        else
            System.out.println("Not Armstrong");
    }

    // 11. Adam number
    static void adam(int n) {
        int original = n, rev = 0;

        while(n > 0) {
            rev = rev * 10 + n % 10;
            n = n / 10;
        }

        int square1 = original * original;
        int square2 = rev * rev;
        int reverse = 0;

        while(square2 > 0) {
            reverse = reverse * 10 + square2 % 10;
            square2 = square2 / 10;
        }

        if(square1 == reverse)
            System.out.println("Adam Number");
        else
            System.out.println("Not Adam Number");
    }

    // 12. Kaprekar number
    static void kaprekar(int n) {
        int square = n * n;
        int temp = n, count = 0;

        while(temp > 0) {
            count++;
            temp = temp / 10;
        }

        int divisor = (int)Math.pow(10, count);
        int left = square / divisor;
        int right = square % divisor;

        if(left + right == n)
            System.out.println("Kaprekar Number");
        else
            System.out.println("Not Kaprekar Number");
    }

    // 13. Happy number
    static void happy(int n) {
        while(n != 1 && n != 4) {
            int sum = 0;

            while(n > 0) {
                int rem = n % 10;
                sum = sum + rem * rem;
                n = n / 10;
            }

            n = sum;
        }

        if(n == 1)
            System.out.println("Happy Number");
        else
            System.out.println("Not Happy Number");
    }

    // 14. Strong number
    static void strong(int n) {
        int original = n, sum = 0;

        while(n > 0) {
            int rem = n % 10;
            int fact = 1;

            for(int i = 1; i <= rem; i++) {
                fact = fact * i;
            }

            sum = sum + fact;
            n = n / 10;
        }

        if(sum == original)
            System.out.println("Strong Number");
        else
            System.out.println("Not Strong Number");
    }

    // 15. Lucas series
    static void lucas(int n) {
        int a = 2, b = 1;

        for(int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            int c = a + b;
            a = b;
            b = c;
        }
        System.out.println();
    }

    // 16. Harshad number
    static void harshad(int n) {
        int original = n, sum = 0;

        while(n > 0) {
            sum = sum + n % 10;
            n = n / 10;
        }

        if(sum != 0 && original % sum == 0)
            System.out.println("Harshad Number");
        else
            System.out.println("Not Harshad Number");
    }

    // 17. Print digits with space
    static void printDigits(String n) {
        for(int i = 0; i < n.length(); i++) {
            System.out.print(n.charAt(i) + " ");
        }
        System.out.println();
    }

    // 18. Print even and odd digits
    static void evenOddDigits(String n) {
        System.out.print("Even: ");

        for(int i = 0; i < n.length(); i++) {
            int digit = n.charAt(i) - '0';

            if(digit % 2 == 0)
                System.out.print(digit + " ");
        }

        System.out.print("\nOdd: ");

        for(int i = 0; i < n.length(); i++) {
            int digit = n.charAt(i) - '0';

            if(digit % 2 != 0)
                System.out.print(digit + " ");
        }
        System.out.println();
    }

    // 19. Disarium number
    static void disarium(int n) {
        int original = n, temp = n;
        int count = 0, sum = 0;

        while(temp > 0) {
            count++;
            temp = temp / 10;
        }

        temp = n;

        while(temp > 0) {
            int rem = temp % 10;
            sum = sum + (int)Math.pow(rem, count);
            count--;
            temp = temp / 10;
        }

        if(sum == original)
            System.out.println("Disarium Number");
        else
            System.out.println("Not Disarium Number");
    }

    // 20. Merge two numbers
    static void merge(String a, String b) {
        System.out.println(a + b);
    }

    // 21. Split phone number
    static void splitPhone(String n) {
        if(n.length() == 10) {
            System.out.println(
                n.substring(0, 3) + "-" +
                n.substring(3, 6) + "-" +
                n.substring(6, 10)
            );
        }
        else {
            System.out.println("Invalid phone number");
        }
    }

    // 22. Integer to binary
    static void binary(int n) {
        if(n == 0) {
            System.out.println(0);
            return;
        }

        String result = "";

        while(n > 0) {
            int rem = n % 2;
            result = rem + result;
            n = n / 2;
        }

        System.out.println(result);
    }

    // Main method
    public static void main(String[] args) {

        System.out.println("Enter choice (1-22):");
        int choice = sc.nextInt();

        switch(choice) {

            case 1:
                printReverseDigits(sc.nextInt());
                break;

            case 2:
                countDigits(sc.nextInt());
                break;

            case 3:
                sumDigits(sc.nextInt());
                break;

            case 4:
                productDigits(sc.nextInt());
                break;

            case 5:
                factorialSum(sc.nextInt());
                break;

            case 6:
                reverseNumber(sc.nextInt());
                break;

            case 7:
                oddEvenCount(sc.nextInt());
                break;

            case 8:
                primeDigits(sc.nextInt());
                break;

            case 9:
                palindrome(sc.nextInt());
                break;

            case 10:
                armstrong(sc.nextInt());
                break;

            case 11:
                adam(sc.nextInt());
                break;

            case 12:
                kaprekar(sc.nextInt());
                break;

            case 13:
                happy(sc.nextInt());
                break;

            case 14:
                strong(sc.nextInt());
                break;

            case 15:
                lucas(sc.nextInt());
                break;

            case 16:
                harshad(sc.nextInt());
                break;

            case 17:
                printDigits(sc.next());
                break;

            case 18:
                evenOddDigits(sc.next());
                break;

            case 19:
                disarium(sc.nextInt());
                break;

            case 20:
                merge(sc.next(), sc.next());
                break;

            case 21:
                splitPhone(sc.next());
                break;

            case 22:
                binary(sc.nextInt());
                break;

            default:
                System.out.println("Invalid Choice");
        }

    }
}
