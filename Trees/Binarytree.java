package Trees;
public class Binarytree
{
    public  class Node
    {
        int data;
        Node left;
        Node right;

        public Node(int data)
        {
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
    private Node root;

//    public  Binarytree()
//    {
//       root=new Node(10);
//       root.left=new Node(5);
//       root.right=new Node(15);
//    }
    public void inorder(Node node)
    {
        if(node==null)
            return;
        inorder(node.left);
        System.out.print(node.data+" ");
        inorder(node.right);
    }
    public void display()
    {
        inorder(root);
    }
    public void insert(int data)
    {
        root=insertrec(root,data);
    }
    public Node insertrec(Node node , int data)
    {
        if(node==null)
            return new Node(data);
        if(data< node.data)
        {
            node.left = insertrec(node.left,data);
        } else if (data> node.data) {
            node.right = insertrec(node.right,data);

        }
        return node;
    }
    static void main() {
        Binarytree tree = new Binarytree();
        tree.insert(10);
        tree.insert(5);
        tree.insert(15);
        tree.insert(7);
        tree.insert(3);
        tree.insert(8);
        tree.display();
    }


}