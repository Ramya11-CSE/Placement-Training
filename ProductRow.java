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
            int prodrow = 1;
            for(int j=0; j<cols; j++) {
                prodrow*= arr[i][j];
            }
            System.out.println("Product of Row " + (i+1) + " = " + prodrow);
        }
        for(int i=0; i<cols; i++) {
            int prodcols = 1;
            for(int j=0; j<rows; j++) {
                prodcols *= arr[j][i];
            }
            System.out.println("Product of Column " + (i+1) + " = " + prodcols);
        }
    }
}
