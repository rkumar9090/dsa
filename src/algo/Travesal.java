package algo;

public class Travesal {

    static void travesal(Node head) {
        while (head != null) {
            System.out.println(head.val);
            head = head.next;
        }

    }

    static void getMiddle(Node head) {
        Node fast = head;
        Node slow = head;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow=slow.next;
        }
        System.out.println(slow.val);

    }

    public static void main(String[] args) {

        // create a hard-coded linked list:
        // 10 -> 20 -> 30 -> 40
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);
        getMiddle(head);

    }
}
