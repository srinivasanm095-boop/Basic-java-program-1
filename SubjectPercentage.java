import java.util.Scanner;
public class SubjectPercentage {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the 5 subject marks");
        int s1=sc.nextInt();
        int s2=sc.nextInt();
        int s3=sc.nextInt();
        int s4=sc.nextInt();
        int s5=sc.nextInt();
        float p=(((s1+s2+s3+s4+s5)*100)/500);
        System.out.println("percentage"+p);


    }
    
}
