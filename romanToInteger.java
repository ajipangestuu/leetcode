package leetcode;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class romanToInteger {
    public static int romanToInt(String s) {
        Map<Character, Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);
        
        int sum = 0;
        int prevValue = 0;
        
        for (char c : s.toCharArray()) {
            int value = map.get(c);
            sum += (value > prevValue) ? (value - 2 * prevValue) : value;
            prevValue = value;
        }
        return sum;
    }
    
    public static void main(String[]args) { 
    Scanner input = new Scanner(System.in);
    
    System.out.println("Enter Roman Numeral cik : " );
    String roman = input.nextLine().toUpperCase();
    
    int result = romanToInt(roman);
    
    System.out.println("Integer result " + result);
    
    input.close();
}
}

