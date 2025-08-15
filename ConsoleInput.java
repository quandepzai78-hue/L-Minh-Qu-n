
package Lec3_Scanner;
import java.util.Scanner;
public class ConsoleInput {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("enter your name: ");
        String name = scanner.nextLine();
        
        System.out.print("enter your age: ");
        int age = scanner.nextInt();
        
        System.out.println("Hello "+ name + ", you are "+ age + " years old.");
        
    }
}
