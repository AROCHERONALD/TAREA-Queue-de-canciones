package umg.edu.gt.handler;

/**
 * Historial simple (LIFO) implementado manualmente con nodos enlazados.
 * No usa estructuras del JDK.
 */
public class SongHistory {

    private Node head;
    private int size;

    public void push(Song song) {
        Node n = new Node(song);
        n.next = head;
        head = n;
        size++;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    /** Imprime el historial desde la más reciente a la más antigua. */
    public void print() {
        if (isEmpty()) {
            System.out.println("[LOG] History is empty.");
            return;
        }
        System.out.println("[LOG] Playback history (most recent first):");
        Node current = head;
        int i = 1;
        while (current != null) {
            System.out.println("  " + i + ". " + current.value.toString());
            i++;
            current = current.next;
        }
    }

    private static class Node {
        final Song value;
        Node next;
        Node(Song value) { this.value = value; }
    }
}
