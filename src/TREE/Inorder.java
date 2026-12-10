package TREE;

public class Inorder {
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data=data;
            left=null;
            right=null;
        }


    }


    public static void inorderTrav(Node root){
        if(root==null){
            return;
        }
        inorderTrav(root.left);
        System.out.print(root.data+" ");
        inorderTrav(root.right);
    }

    public static void main(String[] args) {

       Node root=new Node(1);
        root.left=new Node(2);
        root.right=new Node(3);
        root.left.left=new Node(4);
        root.right.left=new Node(5);
        root.right.right=new Node(6);

        inorderTrav(root);
        ;
    }
}
