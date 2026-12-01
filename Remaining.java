import java.util.Scanner;
public class Remaining {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a value");
        int a=sc.nextInt();
        System.out.println("Enter b value");
        int b=sc.nextInt();
        int remainder=a%b;
        System.out.println("remainder of value "+remainder);
    }
    
}
