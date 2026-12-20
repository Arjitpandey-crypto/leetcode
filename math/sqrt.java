//leetcode :- 69
import java.util.*;
public class sqrt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int ans = 0;
        for(int i = 0; i<=x; i++){
            if((long)i * i <= x){
                ans = i;
            }
            else{
                break;
            }


        }
         System.out.println(ans);
    }
}
