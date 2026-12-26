package tools;// this created it a package

public class calc{
    public int add(int n1,int n2){
        return n1+n2;
    }
    public int sub(int n1,int n2){
        return n1-n2;
    }
    public int prod(int n1,int n2){
        return n1*n2;
    }
    public int div(int n1,int n2){
        return n1/n2;
    }
}

class myobject{
    public static void main(String arr[]){
        System.out.println("CALCULATOR");
        int num1 = 5,num2 = 6;
        calc clc = new calc(); //object created by the name of this "calc"
        System.out.println("Enter your choice");
        System.out.println("1. Add\n2. Subtract\n3. Divide\n4. multiply");
        int choice = 1;
        if (choice == 1){
            int result = clc.add(num1,num2);
            System.out.println(result);
        }
        else if (choice == 2){
            int result = clc.sub(num1,num2);
            System.out.println(result);
        }
        else if (choice == 3){
            int result = clc.div(num1,num2);
            System.out.println(result);
        }
        else if (choice == 4){
            int result = clc.prod(num1,num2);
            System.out.println(result);
        }
        else{

        }
    }
}