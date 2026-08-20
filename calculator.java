import java.util.Scanner;
public class calculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a  value of a:");
        int a = sc.nextInt();
        System.out.println("Enetr a value of b:");
        int b = sc.nextInt();
        System.out.println("Addition =  "+(a+b));
        System.out.println("Subtraction =  "+(a-b));
        System.out.println("Multiplicaton =  "+(a*b));
        System.out.println("Division =  "+(a/b));

        sc.close();
    }
    
}
