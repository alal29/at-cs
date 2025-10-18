
public class VTree {
    private class Node {
        private Comparable value;
        private Node left;
        private Node right;
        public Node(Comparable val, Node l, Node r) {
            value = val; left = l; right = r;
        }
        public String toString(){ return value+""; }
    }
    private Node root;
    public VTree(){ root = null; }
    public void add(Comparable v){ root = addRec(root, v); }
    private Node addRec(Node n, Comparable v){
        if (n==null) return new Node(v,null,null);
        if (v.compareTo(n.value) < 0) n.left = addRec(n.left, v);
        else if (v.compareTo(n.value) > 0) n.right = addRec(n.right, v);
        return n;
    }
    public boolean search(Comparable v){ return searchRec(root, v); }
    private boolean searchRec(Node n, Comparable v){
        if (n==null) return false;
        int c = v.compareTo(n.value);
        if (c==0) return true;
        if (c<0) return searchRec(n.left, v);
        return searchRec(n.right, v);
    }
    public int numNodes(){ return numNodes(root); }
    private int numNodes(Node n){ if (n==null) return 0; return 1+numNodes(n.left)+numNodes(n.right); }
    public int numLevels(){ return numLevels(root); }
    private int numLevels(Node n){ if (n==null) return 0; return 1+Math.max(numLevels(n.left), numLevels(n.right)); }
    public boolean isFull(){
        return isFull(root);
    }
    private boolean isFull(Node n){
        if (n==null) return true;
        if ((n.left==null) != (n.right==null)) return false;
        return isFull(n.left) && isFull(n.right);
    }
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        toOrder(root, sb);
        if (sb.length()>1) sb.setLength(sb.length()-2);
        sb.append("]");
        return sb.toString();
    }
    private void toOrder(Node n, StringBuilder sb){
        if (n==null) return;
        toOrder(n.left, sb);
        sb.append(n.value).append(", ");
        toOrder(n.right, sb);
    }
}
