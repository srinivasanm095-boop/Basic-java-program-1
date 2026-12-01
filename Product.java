import java.util.Scanner;
public class Product {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the quality");
        int q=sc.nextInt();
        System.out.println("Enter the unit price");
        double up=sc.nextDouble();
        double tp=(q*up);
        System.out.println("total price"+tp);
    }
    
}
