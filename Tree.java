
public class Tree {

    private class Node {
        private int data;
        private Node left;
        private Node right;

        public Node(int d, Node l, Node r) {
            data = d;
            left = l;
            right = r;
        }

        public Node(int d) {
            data = d;
            left = null;
            right = null;
        }

        public int getData() {
            return data;
        }
        public Node getLeft(){ return left; }
        public Node getRight(){ return right; }
        public void setLeft(Node n){ left = n; }
        public void setRight(Node n){ right = n; }
    }

    private Node root;

    public Tree(){
        root = null;
    }

    public void addN(int value){
        root = add(root, value);
    }

    // insert value, no duplicates (ignore)
    public Node add(Node curr, int value) {
        if (curr == null) return new Node(value);
        if (value == curr.getData()) return curr; // ignore duplicates
        if (value < curr.getData()) curr.setLeft(add(curr.getLeft(), value));
        else curr.setRight(add(curr.getRight(), value));
        return curr;
    }

    public boolean search(int val){
        return finder(root, val) != null;
    }
    private Node finder(Node curr, int val){
        if (curr == null) return null;
        if (curr.getData() == val) return curr;
        if (val < curr.getData()) return finder(curr.getLeft(), val);
        return finder(curr.getRight(), val);
    }

    // remove value if present
    public void remove(int val){
        root = removeRec(root, val);
    }
    private Node removeRec(Node curr, int val){
        if (curr == null) return null;
        if (val < curr.getData()){
            curr.setLeft(removeRec(curr.getLeft(), val));
        } else if (val > curr.getData()){
            curr.setRight(removeRec(curr.getRight(), val));
        } else {
            // found node
            if (curr.getLeft()==null) return curr.getRight();
            if (curr.getRight()==null) return curr.getLeft();
            // two children: find inorder successor
            Node succ = curr.getRight();
            while (succ.getLeft()!=null) succ = succ.getLeft();
            curr.data = succ.getData();
            curr.setRight(removeRec(curr.getRight(), succ.getData()));
        }
        return curr;
    }

    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        inOrder(root, sb);
        if (sb.length()>1) sb.setLength(sb.length()-2);
        sb.append("]");
        return sb.toString();
    }

    private void inOrder(Node n, StringBuilder sb){
        if (n==null) return;
        inOrder(n.getLeft(), sb);
        sb.append(n.getData()).append(", ");
        inOrder(n.getRight(), sb);
    }
}
