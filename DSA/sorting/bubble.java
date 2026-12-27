package sorting;

public class bubble {
    public void BubbleSort(int[] nums){
        int[] temp = nums;
        int count =0, min =0;
        for (int n:nums){
            count++;
        }
        for (int i=0;i<count;i++){
            if(nums[i] < min){
                min = nums[i];
            }
        }
    }
    public static void main(String args[]){
        int[] nums = {61,2,1,3,12};
        BubbleSort(nums);
    }
}
