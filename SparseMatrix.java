import java.util.*;
class SparseMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] arr = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int count = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (arr[i][j] == 0) {
                    count++;
                }
            }
        }
        if (count > (rows * cols) / 2) {
            System.out.println("Sparse Matrix");
        }
        else {
            System.out.println("Not a Sparse Matrix");
        }
    }
}