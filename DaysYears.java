import java.util.Scanner;
public class DaysYears {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of days");
        int d=sc.nextInt();
        int years=d/365;
        int remainingdays=d%365;
        int weeks=remainingdays/7;
        int remaining=remainingdays%7;
        System.out.println("number of years"+years);
        System.out.println("number of weeks"+weeks);
        System.out.println("remaining days"+remaining);
    sc.close();
    }

}
