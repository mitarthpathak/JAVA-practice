
class queuesetup{
        int front = 0;
        int rear = -1;
        int size = 0;
        int[] arr = new int[5];
        void enqueue(int data){
            rear++;
            arr[rear] = data;
            size ++;
            }
        public int dequeue(){
            int data = arr[front];
            front ++;
            return data;
        }
        public void show() {
            for (int i = front; i < size; i++) {
                System.out.println(arr[i] + " ");
            }
            System.out.println(" ");
        }
}
class queue{
    public static void main(String[] args){
        queuesetup q1= new queuesetup();
        q1.enqueue(45);
        q1.enqueue(65);
        q1.enqueue(4);
        q1.enqueue(5);
        q1.enqueue(111);
        int n = q1.dequeue();   //it'll remove the first value
        q1.show();
    }
}