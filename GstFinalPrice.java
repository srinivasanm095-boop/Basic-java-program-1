import java.util.Scanner;
public class GstFinalPrice {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the price");
        double p=sc.nextDouble();
        System.out.println("Enter gst");
        double gst=sc.nextDouble();
        double GstFinalPrice=(p*gst)/100;
        double finalPrice=GstFinalPrice+p;
        System.out.println("gst price"+GstFinalPrice);
        System.out.println("finalPrice of the product"+finalPrice);
    }
    
}
