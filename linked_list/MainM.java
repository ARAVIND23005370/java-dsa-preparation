package linked_list;

public class MainM {

    public static void main() {

        Linked_List list = new Linked_List();
        list.insertfirst(30);
        list.insertfirst(20);
        list.insertfirst(10);
        list.insertfirst(40);
        list.insertfirst(50);
        list.insertfirst(60);
        list.insertlast(10000);
        list.display();
//        boolean res=list.search(5);
//        System.out.println(res);
//        list.deletefirst();
        list.deletelast();
        list.insertAt(5,3);
        System.out.println(Linked_List.size);
        list.display();
    }
}
