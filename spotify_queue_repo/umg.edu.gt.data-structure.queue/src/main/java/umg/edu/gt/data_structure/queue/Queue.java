package umg.edu.gt.data_structure.queue;

/**
 * Cola (FIFO) genérica implementada manualmente con nodos enlazados.
 *
 * Reglas de complejidad:
 * - enqueue: O(1)
 * - dequeue: O(1)
 *
 * Nota: No expone nodos internos.
 */
public class Queue<T> {

    private Node<T> head; // primero en salir
    private Node<T> tail; // último en entrar
    private int size;

    /**
     * Inserta un elemento al final de la cola.
     * Complejidad: O(1)
     */
    public void enqueue(T item) {
        Node<T> node = new Node<>(item);

        if (isEmpty()) {
            head = tail = node;
        } else {
            tail.next = node;
            tail = node;
        }

        size++;
    }

    /**
     * Extrae y retorna el elemento del frente (FIFO).
     * Complejidad: O(1)
     *
     * @throws EmptyQueueException si la cola está vacía
     */
    public T dequeue() {
        if (isEmpty()) {
            throw new EmptyQueueException("Cannot dequeue() from an empty queue.");
        }

        T value = head.value;
        head = head.next;

        // Si quedó vacía, también limpiamos tail
        if (head == null) {
            tail = null;
        }

        size--;
        return value;
    }

    /**
     * Retorna (sin extraer) el elemento del frente.
     *
     * @throws EmptyQueueException si la cola está vacía
     */
    public T peek() {
        if (isEmpty()) {
            throw new EmptyQueueException("Cannot peek() from an empty queue.");
        }
        return head.value;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    // ===== Extensiones (NO rompen FIFO) =====

    /**
     * Inserta un elemento al frente de la cola.
     * Útil para funcionalidades como "addNext".
     * Complejidad: O(1)
     */
    public void enqueueFront(T item) {
        Node<T> node = new Node<>(item);

        if (isEmpty()) {
            head = tail = node;
        } else {
            node.next = head;
            head = node;
        }

        size++;
    }

    /**
     * Recorre la cola para verificar si existe un elemento.
     * Complejidad: O(n). (No afecta reglas de enqueue/dequeue).
     */
    public boolean contains(T item) {
        Node<T> current = head;
        while (current != null) {
            if (item == null) {
                if (current.value == null) return true;
            } else if (item.equals(current.value)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }
}
