package linked_list;

public class linkedList {

    Node head;
    static int size=0;
    void insertfirst(int val)
    {
        Node newnode = new Node(val);
        newnode.next=head;
        head=newnode;
        size++;
    }
    void display()
    {
        Node temp = head;
        while(temp!=null)
        {
            System.out.print(temp.data+" -> ");
            temp=temp.next;
        }
        System.out.println("Null");
    }

    void delete(int index)
    {
        Node temp = head;
        for(int i=0;i<index-1;i++)
        {
            temp=temp.next;
        }
        temp.next=temp.next.next;
    }
//     void mergetwo(linkedList list1)
//    {
//
//    }
    public static void main() {

        linkedList list = new linkedList();
        list.insertfirst(10);
        list.insertfirst(30);
        list.insertfirst(50);
//        linkedList list= new linkedList();
        list.insertfirst(20);
        list.insertfirst(40);
        list.insertfirst(60);
        list.display();
        list.delete(3);
        list.display();

//        list.mergetwo(list1);

    }

}