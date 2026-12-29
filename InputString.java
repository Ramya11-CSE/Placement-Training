import java.util.*;
class InputString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /*String[] arr = {"1","2","3","4","5","6","7"};
        int sum =0;
        for(int i=0; i<arr.length; i++) {
            sum+=Integer.parseInt(arr[i]);
        }
        System.out.println(sum);*/
        String s = "1,2,3,4,5";
        //String[] arr = s.split(",");
        System.out.println(s.split(","));
    }
}