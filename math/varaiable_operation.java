//leetcode problem:-2011

import java.util.*;
public class varaiable_operation {
    public static int operation(String[] operation){
        int x =0;
        for(int i =0; i<operation.length; i++){
            if(operation[i].equals("--x") || operation[i].equals("x--")){
                x = x-1;
            }
            else{
                x = x+1;
            }
        }
        return x;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String operation[] = new String[n];
        for(int i = 0; i<n; i++){
            operation[i] = sc.next();

        }
        System.out.println(operation(operation));
    }
}
