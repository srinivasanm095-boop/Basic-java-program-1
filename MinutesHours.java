import java.util.Scanner;
public class MinutesHours {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the minutes");
        int m=sc.nextInt();
        int h=m/60;
        int r=m%60;
        System.out.println("hours"+h);
        System.out.println("remaining miutes"+r);

    }
    
}
