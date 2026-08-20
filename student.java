import java.util.Scanner;
public class student {
    static String name;
    static String college;
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name:");
        name = sc.nextLine();
        System.out.println("Enter your college name:");
        college = sc.nextLine();
        display();
        sc.close();
    }
    static void display(){
        System.out.println("My name is "+name);
        System.out.println("My college name is "+college);
    }
}
