package week16;


/**
 * Write a description of class question4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class question4
{
    public static void main(String[] args)
    {
        String word = "trees are GREEN. green are TREES";
        System.out.println(word.toUpperCase());
        word = word.trim();
        String words[] = word.split("\\s+");
        
        StringBuilder sb = new StringBuilder();
        
        for(int i = 0; i < words.length; i++)
        {
            String f = words[i].substring(0,1).toUpperCase();
            String r = words[i].substring(1).toLowerCase();
            sb.append(f).append(r).append(" ");
        }
        
        System.out.println(sb.toString().trim());
        
    }
}