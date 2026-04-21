public class DoublyLinkedListDemo {
    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);

        a.next = b;
        b.prev = a;
        b.next = c;
        c.prev = b;

        Node temp = a;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}
