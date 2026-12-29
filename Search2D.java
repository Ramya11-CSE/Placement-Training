import java.util.*;
class Search2D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int arr[][] = new int[rows][cols];
        for(int i=0; i<rows; i++) {
            for(int j=0; j<cols; j++) {
                arr[i][j]=sc.nextInt();
            }
        }
        int t = sc.nextInt();
        boolean search = false;
        for(int i=0; i<rows; i++) {
            for(int j=0; j<cols; j++) {
                if(arr[i][j]==t) {
                    search = true;
                    System.out.println("Found");
                }
            }
        }
        if(!search) {
            System.out.println("Not Found");
        }
    }
}