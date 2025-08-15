
package Lec3_Scanner;
import java.util.Scanner;
public class ScannerStrings {
    public static void main(String args[])
    {
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("enter a multi-woed sentence: ");
        String sentence = keyboard.nextLine();
        System.out.println(sentence);
        
        System.out.print("enter a one word string: ");
        String s = keyboard.next();
        System.out.println(s);
    }
}
