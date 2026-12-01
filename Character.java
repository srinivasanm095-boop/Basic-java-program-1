import java.util.Scanner;
public class Character {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the character");
        char ch=sc.next().charAt(0);
        if(ch>='A'&&ch<='Z'){
            System.out.println("upper letter ");
        }
        else if(ch>='a'&&ch<='z'){
            System.out.println("lower letter");
        }
        else if(ch>='0'&&ch<='9'){
            System.out.println("digits");
        }
        else{
            System.out.println("specail character");
        }
    }
}
