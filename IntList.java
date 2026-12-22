public class IntList {
    private int size;
    private static class Node {
        int value;
        Node next;

        Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    private Node head;
    private Node tail;

    private Node node(int index) {
        Node current = head;
        for (int i = 0; i < index; i++) current = current.next;
        return current;
    }


    public int size() {
        return size;
    }

    public int capacity() {
        return size;
    }

    public void add(int value) {
        add(size, value);
    }

    private void check(int index, boolean inserting) {
        int limit = inserting ? size : size - 1;
        if (index < 0 || index > limit)
            throw new IndexOutOfBoundsException("Неприпустимий індекс: " + index);
    }

    public int get(int index) {
        check(index, false);
        return node(index).value;
    }

    public void add(int index, int value) {
        check(index, true);
        if (index == 0) {
            head = new Node(value, head);
            if (size == 0) tail = head;
        } else if (index == size) {
            tail.next = new Node(value, null);
            tail = tail.next;
        } else {
            Node previous = node(index - 1);
            previous.next = new Node(value, previous.next);
        }
        size++;
    }

    public int remove(int index) {
        int old = get(index);
        if (index == 0) {
            head = head.next;
            if (head == null) tail = null;
        } else {
            Node previous = node(index - 1);
            previous.next = previous.next.next;
            if (previous.next == null) tail = previous;
        }
        size--;
        return old;
    }
}
