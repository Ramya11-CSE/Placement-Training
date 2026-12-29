import java.util.*;
class PrimaryDiagonal {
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
        //int sum=0;
        int prod =1;
        for(int i=0; i<rows; i++) {
            //sum+=arr[i][i];
            prod*=arr[i][rows-i-1];
            //System.out.println(arr[i][i]);
            
        }
        //System.out.println(sum);
        System.out.println(prod);
    }
}