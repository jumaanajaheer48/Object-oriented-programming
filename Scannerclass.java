import java.util.Scanner;
public class Scannerclass{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a name:");
        String name = sc.nextLine();
        System.out.println("Enter your age:");
        int age = sc.nextInt();
        System.out.println("My name is "+name);
        System.out.println("I am "+age+" years old");
        sc.close();

    }
}
