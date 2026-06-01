package Trees;

public class Binarytree1 {

    static class Node
    {
        int val;
        Node right;
        Node left;

        Node(int val)
        {
            this.val=val;
            left=right=null;
        }
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right= new Node(3);
        root.left.left = new Node(4);
        root.right.right=new Node(5);
    }
}
