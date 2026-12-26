package learningJava;

//BUBBLE SORT-
// class Sorting{
//     public static void main(String arr[]){
//         int nums[] =  {6,8,4,7,5,1};
//         int c =0;
//         for (int i =0; i<nums.length;i++){
//             //System.out.println(n);
//             for (int j =0; j<nums.length-i-1;j++){
//                 if (nums[j]>nums[j+1]){
//                     int temp = nums[j];
//                     nums[j] = nums[j+1];
//                     nums[j+1] = temp;
                    
//                 }
//                 System.out.print(nums[j]);
//             }
//             System.out.println();
//         }
//         for (int n: nums){
//             System.out.print(n);
//         }
//     }
// }


//SELECTION SORT- 
// class sorting{
//     public static void main(String arr[]){
//          int nums[] =  {6,8,4,7,5,1};
//          int size = nums.length;
//          int temp = 0;
//          int minIndex = -1;
//          for (int i =0;i<size-1;i++){
//             minIndex = i;
//             for (int j =i+1; j<size; j++){
//                     if (nums[minIndex] >nums[j])
//                     {
//                         minIndex = j;
//                     }

//             }
//             temp = nums[minIndex];
//             nums[minIndex] = nums[i];
//             nums[i]= temp;
//             for (int num: nums){
//              System.out.print(num);
//             }
//             System.out.println();
//          }
//          System.out.println("the final sorted array is :");
//          for (int n: nums){
//              System.out.print(n);
//          }
//     }
// }



//INSERTION SORT 
// class sorting
// {
//     public static void main(String ar[])
//     {
//          int arr[] = {5,4,6,3,1};

//          for (int i=1;i<arr.length;i++)
//          {
//                 int key = arr[i];
//                 int j = i-1;

//                 while (j>=0 && arr[j]>key)
//                 {
//                     arr[j+1]=arr[j];
//                     j--;
//                 }
//             arr[j+1]=key;
//          }

//          for (int n: arr)
//          {
//             System.out.println(n);
//          }
//     }
// }






//QUICK SORT 
class sorting{
    public static int quicksort(int arr[], int low, int high){
        int pi = partition(arr,low,high);
        if (low<high){
            quicksort(arr, low, pi-1);
            quicksort(arr, pi+1, high);
        }
        return 1;
    }
    public static int partition(int arr[], int low, int high){
        int pivot = arr[high];
        int i = low - 1;

        for (int j= low;j<high;j++){
            if(arr[j] < pivot){
                i++;
                int temp = arr[i];
                arr[i] = arr[i];
                arr[j] = temp;
            }
        }
        int temp = arr[i+1];
        arr[i+1] = arr[high];
        arr[high] = temp;

        return i+1;
    }
    public static void main(String a[]){
            int num[] = {8,77,6,515,44,1,6435,3};
            System.out.println("the unsorted array is : ");
            for (int n: num){
                System.out.print(n + " ");
            }

            quicksort(num, 0, num.length-1);
            System.out.println();
            System.out.println("the sorted array is : ");
            for (int n: num){
                System.out.print(n + " ");
            }
    }
}