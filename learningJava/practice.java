package learningJava;

import java.util.*;

public class practice {
    public static void main(String args[]){
        System.out.println("enter an array");
        Scanner sc = new Scanner(System.in);

        int nums[] = new int[9];
        for (int i=0; i<nums.length;i++){
            nums[i]=sc.nextInt();
        }
        int max =0, min =0, sum = 0;
        int[] nums_reversed = new int[nums.length];
        System.out.println("the entered array is:");
        for (int i:nums){
            System.out.println(i);
            if (i < min){
                min = i;
            }
            if (i > max){
                max = i;
            }
            sum += i;
        }
        System.out.println("the smallest number here is : "+min);
        System.out.println("the largest number here is : "+max);
        System.out.println("the sum of the arrray : " + sum);
        int i=0;
        for (i=nums.length-1;i>=0;i--){
            nums_reversed[nums.length -1 - i]=nums[i];
        }

        System.out.println(" the reversed array is:");
        for (int n:nums_reversed){
            System.out.println(n);
        }
    }  
}
