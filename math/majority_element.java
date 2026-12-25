//leetcode problem:-169

import java.util.*;
public class majority_element {
    public static int element(int[] nums){
        int count = 0;
        int candidate = 0;
        for(int i = 0; i<nums.length; i++){
            if(count==0){
                candidate = nums[i];
            }
            if(nums[i]==candidate){
                count++;
            }
            else{
                count--;
            }
           
        }
        return candidate;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int nums[] = new int[n];

        System.out.println("Enter array elements:");

        for(int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        System.out.println("Majority Element: " + element(nums));

          
        }    }

