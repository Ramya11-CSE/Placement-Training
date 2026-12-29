import java.util.*;
class SumRow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int arr[][] = new int[rows][cols];
        for(int i=0; i<rows; i++) {
            for(int j=0; j<cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        for(int i=0; i<rows; i++) {
            int sumrow = 0;
            for(int j=0; j<cols; j++) {
                sumrow += arr[i][j];
            }
            System.out.println("Sum of Row " + (i+1) + " = " + sumrow);
        }
        for(int i=0; i<cols; i++) {
            int sumcols = 0;
            for(int j=0; j<rows; j++) {
                sumcols += arr[j][i];
            }
            System.out.println("Sum of Column " + (i+1) + " = " + sumcols);
        }
    }
}
