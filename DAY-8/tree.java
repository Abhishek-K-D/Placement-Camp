/**
 * tree
 */
public class tree {

    // static class Node {
    // int data;
    // Node left, right;

    // Node(int data) {
    // this.data = data;
    // }
    // }

    // static void inorder(Node head) {
    // if (head == null)
    // return;
    // inorder(head.left);
    // System.out.print(head.data + " ");
    // inorder(head.right);
    // }

    // public static void main(String[] args) {
    // Node root = new Node(1);
    // root.left = new Node(2);
    // root.right = new Node(3);
    // root.left.left = new Node(4);
    // root.left.right = new Node(5);
    // root.right.left = new Node(6);
    // root.right.right = new Node(7);
    // inorder(root);
    // }

    // static class Node {
    //     int data;
    //     Node left;
    //     Node right;

    //     Node(int data) {
    //         this.data = data;
    //     }
    // }

    // static void preorder(Node head) {
    //     if (head == null)
    //         return;
    //     System.out.print(head.data + " ");
    //     preorder(head.left);
    //     preorder(head.right);
    // }

    // public static void main(String[] args) {
    //     Node root = new Node(1);
    //     root.left = new Node(2);
    //     root.right = new Node(3);
    //     root.left.left = new Node(4);
    //     root.left.right = new Node(5);
    //     root.right.left = new Node(6);
    //     root.right.right = new Node(7);
    //     preorder(root);
    // }
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    static void postorder(Node head) {
        if (head == null)
            return;
        postorder(head.left);
        postorder(head.right);
        System.out.print(head.data + " ");
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        postorder(root);
    }
}