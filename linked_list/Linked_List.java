package linked_list;

public class Linked_List
{
        Node head;
        Node tail;
        static int size=0;

    void insertfirst(int val)
    {
        Node newnode = new Node(val);
        newnode.next = head;
        head = newnode;
        size++;
    }

    void display()
    {
        Node temp = head;
        while(temp!=null)
        {
            System.out.print(temp.data+" -> ");
            temp = temp.next;
        }
        System.out.println("Null");
    }
     void insertlast(int val)
     {
        Node newnode = new Node(val);
         if(head==null)
         {
             head=newnode;
             size++;
             return;
         }
         Node temp = head;
         while(temp.next!=null)
         {
             temp=temp.next;
         }
         temp.next=newnode;
         size++;
     }

     boolean search(int val)
     {
         Node temp = head;
         while(temp!=null)
         {
             if(temp.data==val)
             {
                 return true;
             }
             temp=temp.next;
         }
         return false;
     }
     void deletefirst()
     {
         if(head==null)
             return;
         head = head.next;
        size--;
     }

     void deletelast()
     {
         if(head==null)
             return;
         if(head.next==null)
         {
             head=null;
         }

         Node temp = head;
         while(temp.next.next!=null)
         {
             temp=temp.next;
         }
         temp.next=null;
     }

     void insertAt(int val , int index)
     {
         if(index==0)
         {
             insertfirst(val);
         }
         if(index==size)
         {
             insertlast(val);
         }
         Node newnode = new Node(val);
         Node temp = head;
         for(int i=0;i<index-1;i++)
         {
             temp=temp.next;
         }
         newnode.next=temp.next;
         temp.next=newnode;
         size++;
     }
}
