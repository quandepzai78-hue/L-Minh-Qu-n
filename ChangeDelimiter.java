
package Lec3_Scanner;
import java.util.Scanner;

public class ChangeDelimiter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        scanner.useDelimiter(",");
        
        System.out.println("Enter numbers separated by commas: ");
        
        while (scanner.hasNext()) {
            if (scanner.hasNextInt()) {
                System.out.println(scanner.nextInt());
            } else {
                scanner.next(); 
            }
        }
    }
}