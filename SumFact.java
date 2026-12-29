import java.util.Scanner;
class SumFact {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum =0;
        for(int i=1; i<=n; i++) {
            int numbers = sc.nextInt();
            int fact = 1;
            for(int j=1; j<=numbers; j++) { //2
                fact = fact * j;
            }
            sum+=fact;
        }
        System.out.print(sum+" ");            
    }
}