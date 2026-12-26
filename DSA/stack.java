//package DSA;
//
//class stacksetup{
//    private int[] arr = new int[5];
//    int top;
//    int size;
//    public stacksetup(){
//        size = arr.length;
//        top = -1;
//    }
//    public void push(int data){
//        top ++;
//        if(top <= size){
//            arr[top] = data;
//        }
//        else {
//            System.out.println("stack overflow");
//        }
//    }
//    public int pop(){
//        if(top>-1){
//            return arr[top --];
//        }
//        else {
//            System.out.println("Stack underflow");
//        }
//        return -1;
//    }
//    public int peek(){
//        return arr[top];
//    }
//    public void printStack(){
//        for (int n:arr){
//            System.out.println(n + " ");
//        }
//        System.out.println();
//    }
//}
//class stack{
//    public static void main(String[] args){
//        stacksetup n1 = new stacksetup();
//        n1.push(44);
//        n1.push(33);
//        n1.push(13);
//        n1.push(73);
//        n1.printStack();
//    }
//}