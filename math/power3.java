//leetcode problem:-326
    import java.util.*;
public class power3 {
    public static void power(int n){
        if(n <= 0){
           System.out.println("false");
        }
        while(n % 3 == 0){
        n = n/3;
        }
        if(n == 1){
           System.out.println("true");
        }else{
          System.out.println("false");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        power(27);

    }
}


