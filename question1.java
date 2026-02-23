package week16;
import java.util.Scanner;


/**
 * Write a description of class question1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class question1
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        String var1 = input.nextLine();
        String var2 = input.nextLine();
        String var3 = input.nextLine();
        
        String con = var1.concat(var2);
        System.out.println(con);
        System.out.println(var3.equals(con));
        
    }
}