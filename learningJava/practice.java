package learningJava;

import java.util.*;

public class practice {
    public static void main(String args[]){
        System.out.println("enter an array");
        Scanner sc = new Scanner(System.in);

        int nums[] = new int[4];
        for (int i=0; i<nums.length;i++){
            nums[i]=sc.nextInt();
        }
        int max =0, min =nums[0], sum = 0,even =0,odd =0;
        int[] nums_reversed = new int[nums.length];
        System.out.println("the entered array is:");
        for (int i:nums){
            System.out.print(i+",");
            if (i < min){
                min = i;
            }
            if (i %2==0){
                even++;
            }
            
            if (!(i %2==0)){
                odd++;
            }
            if (i > max){
                max = i;
            }
            sum += i;
        }
        //finding the second largest number:
        //since max is the maximum number
        // int t1= nums[0],secondLargest=0;
        // for (int i:nums){
        //     if (i != max){
        //         if (i>t1){
        //             secondLargest =i;
        //             t1=i;
        //         }
        //     }
        // }
        System.out.println("the smallest number here is : "+min);
        System.out.println("the largest number here is : "+max);
        // System.out.println("the second largest number here is : "+secondLargest);
        System.out.println("the sum of the arrray : " + sum);
        System.out.println("the count of even number is : " + even);
        System.out.println("the count of odd number is : " + odd);

        int i=0;
        for (i=nums.length-1;i>=0;i--){
            nums_reversed[nums.length -1 - i]=nums[i];
        }

        // the array after removing the duplicates is:
        int[] unique = new int[nums.length];
        int count = 0;
        for (int k = 0; k < nums.length; k++) {
            boolean seen = false;
            for (int j = 0; j < count; j++) {
                if (unique[j] == nums[k]) { seen = true; break; }
            }
            if (!seen) unique[count++] = nums[k];
        }
// unique[0..count-1] holds the deduplicated values
        System.out.println();

        // System.out.println(" the reversed array is:");
        // for (int n:nums_reversed){
        //     System.out.println(n);
        // }
    }  
}
