
class node
{
    int val;
    node next;
    node(int val)
    {
        this.val = val;
    }
}

class LinkedList1
{
    node head;
    node tail;
    void AddAtHead(int val)
    {
        node temp = new node(val);
        if (tail==null)
        {
            head = tail = temp;
        }
        else
        {
            temp.next = head;
            head = temp;
        }
    }
    void AddAtTail(int val)
    {
        node temp = new node(val);
        if (tail==null)
        {
            head = tail = temp;
        }
        else
        {
            tail.next = temp;
            tail = temp;
        }
    }
}

class addinlist
{
    public static void display(node head){
        node temp = head;
        while(temp!=null)
        {
            System.out.print(temp.val + " ");
            temp =  temp.next;
        }
    
    }
    public static void insert(node head, int val,int idx)
    {
        node t = new node(val);
        
        //starting to triverse to stop just before the required index
        node temp = head;
        for (int i = 0; i<idx-1; i++)
        {
            temp = temp.next;
        }
        t.next = temp.next;
        temp.next = t;
    }
    public static void delete(node head, int idx){
        node temp = head;
        for (int i =0; i < idx -1; i++)
        {
            temp = temp.next;
        }
        temp.next = temp.next.next;
    }
    public static void main(String args[])
    {
        LinkedList1 l = new LinkedList1();
        l.AddAtHead(10);
        l.AddAtTail(77);
        l.AddAtTail(44);
        l.AddAtHead(140);
        l.AddAtTail(4);
        l.AddAtHead(1110);
        display(l.head);   //since l.head = a
        System.out.println("\nafter making changes to linkedList: \n");
        insert(l.head, 56 , 5);
        delete(l.head, 4);
        display(l.head);
    }
}