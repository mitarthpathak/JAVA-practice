package learningJava;

import java.io.InputStreamReader;
import java.util.Scanner;
class scanner{
    public static void main(String arr[]){
        System.out.println("enter the value: \n");
        Scanner sc = new Scanner(System.in);//scanning it 
        int num = sc.nextInt();//storing the value
        System.out.println("the entered value is:" + num);

        Scanner name = new Scanner(System.in);
        String Name = name.nextLine();
        System.out.println("the entered user name is: " + Name);
    }
}