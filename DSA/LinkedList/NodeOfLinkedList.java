package LinkedList;
class node{
    int val;
    node next;
    node(int val){
        this.val = val;
    }
}
public class NodeOfLinkedList{
    public static int get(node head, int idx){
        node temp = head;
        for (int i=1; i<=idx; i++)
        {
            temp =  temp.next;
        }
        return temp.val;

    }
    public static void display(node head){
        node temp = head;
        while(temp!=null)
        {
            System.out.print(temp.val + " ");
            temp =  temp.next;
        }
        

    }
    
    public static void main(String args[]){
        node a = new node(30); 
        node b = new node(40); 
        node c = new node(60); 
        a.next = b;
        b.next = c;
        node temp = a;
        System.out.println(get(a,1));
        display(a);
    }
}