package LinkList;

public class Node2 {
    int data;
    Node2 next;

    Node2(int data) {
        this.data = data;
        this.next = null;
    }
}

class linkList
{
    Node head;

    void insertfirst(int data)
    {
        Node newnode = new Node(data);
        newnode.next=head;
        head=newnode;
    }
    void insertend(int data)
    {
        Node newnode = new Node(data);
        if(head==null)
        {
            head=newnode;
            return;
        }
        Node temp = head;
        while(temp.next!=null)
        {
            temp=temp.next;
        }
        temp.next=newnode;
    }
    void insertpos(int pos , int data)
    {
        Node newnode = new Node(data);

        if(pos==1)
        {
            newnode.next=head;
            head=newnode;
            return;
        }
        Node temp=head;
        for(int i=1;i<pos-1&&temp==null;i++)
        {
            temp=temp.next;
        }
        if(temp==null)
            return;
        newnode.next=temp.next;
        temp.next=newnode;
    }

    void deletefirst()
    {
        if(head==null)
            return;
        head=head.next;
    }
    void deletelast()
    {
        if(head==null || head.next==null)
        {
            head=null;
            return;
        }
        Node temp=head;
        while(temp.next.next!=null)
        {
            temp=temp.next;
        }
        temp.next=null;
    }
    void deletepos(int pos)
    {
        if(pos==1)
        {
            deletefirst();
        }
        Node temp=head;
        for(int i=1;i<pos-1 && temp!=null;i++)
        {
            temp=temp.next;
        }
        if(temp==null) return;
        temp.next=temp.next.next;
    }
    void display()
    {
        Node temp=head;
        while(temp.next!=null)
        {
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("null");
    }
}
