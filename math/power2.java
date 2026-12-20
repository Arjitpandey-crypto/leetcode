//leetcode problem:-231

import java.util.*;
public class power2 {
    public static void power(int n){
        if(n <= 0){
           System.out.println("false");
        }
        while(n % 2 == 0){
        n = n/2;
        }
        if(n == 1){
           System.out.println("true");
        }else{
          System.out.println("false");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        power(16);

    }
}
