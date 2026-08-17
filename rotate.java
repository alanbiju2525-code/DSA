void rotateRight(int n) {

    if (head == null || head.next == null || n == 0) {
        return;
    }

    // Find length and last node
    Node temp = head;
    int length = 1;

    while (temp.next != null) {
        temp = temp.next;
        length++;
    }

    // Avoid unnecessary rotations
    n = n % length;

    if (n == 0) {
        return;
    }

    // Find the new last node
    int steps = length - n;

    Node current = head;

    for (int i = 1; i < steps; i++) {
        current = current.next;
    }

    // current is the new last node
    Node newHead = current.next;

    // Make the list circular
    current.next = null;
    temp.next = head;

    // Update head
    head = newHead;
}