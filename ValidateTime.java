import java.util.Scanner;
class ValidateTime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /*int hour = sc.nextInt();
        int min = sc.nextInt();
        if(hour>=0 && hour<=23 && min>=0 && min<=59) {
            System.out.println("Valid Time");
        } 
        else {
            System.out.println("Invalid Time");
        }*/
       String time = sc.next();
       String[] parts = time.split(":");
       int hour = Integer.parseInt(parts[0]);
       int min = Integer.parseInt(parts[1]);
       if(hour>=0 && hour<=23 && min>=0 && min<=59) {
        System.out.println("Valid Time");
        return;
       }
       System.out.println("Not Valid Time");
    }
}