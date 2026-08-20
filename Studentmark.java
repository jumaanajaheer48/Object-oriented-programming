import java.util.Scanner;
public class Studentmark {
    public static void main(String[] args){
        Scanner sc =  new Scanner(System.in);
        System.out.println("Enter your name:");
        String name = sc.nextLine();
        System.out.println("Enter your English marks:");
        int english = sc.nextInt();
        System.out.println("Enter your Tamil mark:");
        int tamil = sc.nextInt();
        sc.close();
    }
    
}
