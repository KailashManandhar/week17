package week16;


/**
 * Write a description of class question5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class question5
{
    public static void main(String[] args)
    {
        String word = "trees are green. green are trees. ";
        String[] words = word.split("\\s+");
        String first = words[0];
        StringBuilder sb = new StringBuilder();
        sb.append(first).append(words[1]).append("007!!!");
        
        System.out.println(sb.toString());
    }
}