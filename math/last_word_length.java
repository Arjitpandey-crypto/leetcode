//leetcode problem:-58

import java.util.*;
public class last_word_length {
    public static int lengthOfLastWord(String s) {
        int count = 0;
        for(int i = s.length() - 1; i >= 0; i--) {
            char ch = s.charAt(i);
            if(ch == ' ') {
                if(count > 0) {
                    break;
                }
            }
            else {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String s = sc.nextLine();
        int result = lengthOfLastWord(s);
        System.out.println("Length of last word: " + result);
    
    }
}


