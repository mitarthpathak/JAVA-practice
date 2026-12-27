package sorting;

public class sortingPractice {
    public static void BubbleSort(int[] nums){
        int[] temp = nums;
        int tpp=0;
        int count =0, min =0;
        for (int i=0;i<nums.length-1;i++){
            for (int j=0;j<nums.length - i -1 ; j++){
                if (nums[j]> nums[j+1]){
                    tpp = nums[j];
                    nums[j]= nums[j+1];
                    nums[j+1]= tpp;
                }
            }
        }
        for (int n:nums){
            System.out.println(n);
        }

    }
    
    
    public static void SelectionSort(int[] nums) {
        for (int i = 0; i < nums.length - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < nums.length; j++) {
                if (nums[j] < nums[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = nums[i];
            nums[i] = nums[minIndex];
            nums[minIndex] = temp;
        }

        for (int num : nums) {
            System.out.println(num);
        }
    }
    public static void main(String args[]){
        int[] nums = {61,2,1,3,12};
        // BubbleSort(nums);
        SelectionSort(nums);
    }
}
