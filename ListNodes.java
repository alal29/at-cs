import java.util.LinkedList;

public class ListNodes {

    private Comparable data;
    private ListNodes next;

    public ListNodes() {
        data = null;
        next = null;
    }

    public ListNodes(Comparable v, ListNodes n) {
        data = v;
        next = n;
    }

    public Comparable getData() {
        return data;
    }

    public void setData(Comparable data) {
        this.data = data;
    }

    public ListNodes getNext() {
        return next;
    }

    public void setNext(ListNodes next) {
        this.next = next;
    }

    @Override
    public String toString() {
        return data.toString();
    }

    public static void main(String[] args) {
        ListNodes b = new ListNodes(3, null);
        ListNodes a = new ListNodes(3, b);
        ListNodes x = new ListNodes(4, a);

        LinkedList<ListNodes> one = new LinkedList<>();

      
        one.add(new ListNodes(4, b));
        one.addLast(a);
        one.add(b);


        System.out.println(one);
    }
}
