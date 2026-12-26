package learningJava;

import java.util.Scanner;
class Demo{
    public static void main(String arr[]){
        int num[]= {1,3,5,6,7,8,9};
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the target value to be searched: ");
        int target = sc.nextInt();
        int result = binarySearch(num,target);
    }
    public static int linearSearch(int n[],int n1){
        int c = 0;
        for (int i=0;i<=(n.length-1);i++){
            //System.out.println(i);
            if (n[i] == n1){
                System.out.println("search success\ntarget at index :" + c);
            }
            c++;
        }
        return -1;
    }
    public static int binarySearch(int n[],int n1){
        int first = 0;
        int last = n.length - 1;
        while(first <= last){
            int mid = (first + last )/2;
            if (n[mid] == n1){
                System.out.println("search success at : " + mid);
                return mid;
            }
            else if (n[mid] <= n1){
                first = mid+1;
            }
            else{
                last = mid-1;
            }
        }
        return -1;
    }
}