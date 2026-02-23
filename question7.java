package week16;


/**
 * Write a description of class question7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class question7
{
    public static void main(String[] args)
    {
        String num = "9847346909";
        boolean b = num.matches("^9[87]\\d{8}$");
        System.out.println(b);
        
    }
}