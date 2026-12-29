import java.util.*;
class ValidDate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String date = sc.next();
        String[] parts = date.split("/");
        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);
        int maxdays = 0;
        if(year>0 && month>=1 && month<=12) {
            if(month==1 || month==3 || month==5 || month==7 || month==8 || month==10 || month==12) {
                maxdays=31;
            }
            else if(month==4 || month==6 || month==9 || month==11) {
                maxdays=30;
            }
            else if(month==2) {
                if(year%400==0 || year%4==0 && year%100!=0) {
                    maxdays=29;
                }
                else {
                    maxdays=28;
                }
            }
        }
            if(day>=1 && day<=maxdays) {
                System.out.println("Valid Date");
            }
            else {
                System.out.println("Not Valid Date");
            }        
    }
}