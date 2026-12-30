package learningJava;

import java.util.*;

public class practice {
    public static void main(String args[]){
        System.out.println("enter an array");
        Scanner sc = new Scanner(System.in);
        //let's say the array is [0,1,2,3,4]
        // int nums[] = new int[4];
        // for (int i=0; i<nums.length;i++){
        //     nums[i]=sc.nextInt();
        // }   
        // int count =nums.length-1, temp =0;
        // temp=nums[0];
        // for (int i=0;i<nums.length-1;i++){
        //         nums[i]=nums[i+1];
        // }
        // nums[count-1]=temp;
        // int count =nums.length-1, temp =0;
        // for (int i=0;i<nums.length;i++){
        //     if (nums[i] == 0){
        //         temp = nums[i];
        //         nums[i] = nums[count];
        //         nums[count] = temp;
        //         count--;
        //     }
        // }

        // TRAVERSAL of array
        // for (int n:nums){
        //     System.out.println(n);
        // }

        // int max =0, min =nums[0], sum = 0,even =0,odd =0;
        // int[] nums_reversed = new int[nums.length];
        // System.out.println("the entered array is:");
        // for (int i:nums){
        //     System.out.print(i+",");
        //     if (i < min){
        //         min = i;
        //     }
        //     if (i %2==0){
        //         even++;
        //     }
            
        //     if (!(i %2==0)){
        //         odd++;
        //     }
        //     if (i > max){
        //         max = i;
        //     }
        //     sum += i;
        // }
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
        // System.out.println("the smallest number here is : "+min);
        // System.out.println("the largest number here is : "+max);
        // System.out.println("the second largest number here is : "+secondLargest);
        // System.out.println("the sum of the arrray : " + sum);
        // System.out.println("the count of even number is : " + even);
        // System.out.println("the count of odd number is : " + odd);

        // int i=0;
        // for (i=nums.length-1;i>=0;i--){
        //     nums_reversed[nums.length -1 - i]=nums[i];
        // }

        //  the array after removing the duplicates is:
        // int[] unique = new int[nums.length];
        // int count = 0;
        // for (int k = 0; k < nums.length; k++) {
        //     boolean seen = false;
        //     for (int j = 0; j < count; j++) {
        //         if (unique[j] == nums[k]) { seen = true; break; }
        //     }
        //     if (!seen) unique[count++] = nums[k];
        // }
// unique[0..count-1] holds the deduplicated values
        // System.out.println();

        // System.out.println(" the reversed array is:");
        // for (int n:nums_reversed){
        //     System.out.println(n);
        // }

        int nums1[] = new int[4];
        int nums2[] = new int[4];
        System.out.println("enter the array one :");
        for (int i=0; i<nums1.length;i++){
            nums1[i]=sc.nextInt();
        }
        System.out.println("enter the array two :"); 
        for (int i=0; i<nums2.length;i++){
            nums2[i]=sc.nextInt();
        }
        int sizeOfNumOfTotal = nums1.length + nums2.length, c =0;
        int nums3[] = new int[sizeOfNumOfTotal];
        for (int i=0;i<sizeOfNumOfTotal-1;i++){
            if (i<=nums1.length-1){
                nums3[i] = nums1[i];
            }
            else {
                nums3[i] = nums2[c];
                c++;
            }
        }
        for (int n:nums3){
            System.out.print(n + ",");
        }

    }  
}
