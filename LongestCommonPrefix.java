package leetcode.LeetCode;
import java.util.Scanner;


/**
 *
 * @author mmanu
 */
public class LongestCommonPrefix {
    public static String longestCommonPrefix(String[] str) {
        if (str == null || str.length == 0) {
            return "";
        }
        
       String prefix = str[0];
       for (int i = 0; i < str.length; i++) {
           while(str[i].indexOf(prefix) != 0) {
               prefix = prefix.substring(0, prefix.length() -1);
               if (prefix.isEmpty()) {
                   return "";
               }
           }
       }
        return prefix;
    }
    
    public static void main (String[]args) {
    Scanner input = new Scanner(System.in);
    
    System.out.println("Masukan Jumlah Kata : ");
    int n = input.nextInt();
    
    String[] str = new String[n];
    
    for (int i = 0; i < n; i++) {
        System.out.println("Masukan kata ke - " + (i + 1) + " : ");
        str[i] = input.next();
    }
    
    String result = longestCommonPrefix(str);
    
        System.out.println("Longest common prefix : " + result);
    
    input.close();
    
}

}


