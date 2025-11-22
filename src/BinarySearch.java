public class BinarySearch {
    Node root;

    public void insert(int data){
        Node newNode = new Node(data);
        if (root == null){
            root = newNode;
            return;
        }
        Node current = root;
        Node parent = null;

        while (current != null){
            parent = current;
            if (data < current.data){
                current = current.left;
            }else {
                current = current.right;
            }
        }
        if (data < parent.data){
            parent.left = newNode;
        }else {
            parent.right = newNode;
        }
    }
    void inOrder(Node root){
        if (root != null){
            inOrder(root.left);
            System.out.println(root.data + " ");
            inOrder(root.right);
        }
    }
    public boolean search(int key){
        Node cur = root;
        while (cur != null) {
            if (key == cur.data) return true;
            cur = (key < cur.data) ? cur.left : cur.right;
        }
        return false;
    }

}
