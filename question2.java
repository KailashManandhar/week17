package week16;
import java.util.Scanner;


/**
 * Write a description of class question2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class question2
{
    public static void main(String[] args)
    {
        
        
        String s = "    aditya is nice boy. j bhaye ni bhai halyo ni. hello hello hello";
        System.out.println(s);
        System.out.println(s.trim());
        s = s.trim();
        System.out.println(s.substring(0,10));
        String[] words = s.split(" ");
        for(int i = 0; i < words.length; i++)
        {
            System.out.println(words[i]);
        }
    }
}