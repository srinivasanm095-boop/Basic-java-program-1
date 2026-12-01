import java.util.Scanner;
public class DiscountProgram{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the bill amount");
        int b=sc.nextInt();
        System.out.println("Enter the discount percentage");
        int p=sc.nextInt();
        int d=((b*p))/100;
        int a=b-d;
        System.out.println("the total amount"+a);
    }
}