import java.util.Scanner;
public class EmployeeGrossSalary {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the salary");
        double s=sc.nextDouble();
        System.out.println("Enter the HRA");
        double hra=sc.nextDouble();
        System.out.println("Enter the DA");
        double da=sc.nextDouble();
        double gs=s+hra+da;
        System.out.println("gross salary"+gs);
    }
    
}
