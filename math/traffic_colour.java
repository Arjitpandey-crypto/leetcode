//leetcode problem:-3894
import java.util.*;
public class traffic_colour {
    public static String traffic(int timer){
        if(timer==0){
            return"Green";
        }
        if(timer==30){
            return"Orange";
        }
        if(timer>30 && timer<=90){
            return "Red";
        }
        else{
           return "Invalid";
        }
         
    }
    
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     System.out.print("Enter timer:");
     int timer = sc.nextInt();
     System.out.println(traffic(timer));

 }   }


