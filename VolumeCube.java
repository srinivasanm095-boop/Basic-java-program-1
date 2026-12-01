import java.util.Scanner;
public class VolumeCube {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the side ");
        int s=sc.nextInt();
        double cube=s*s*s;
        System.out.println("volume of the cube"+cube);
    }
    
}
