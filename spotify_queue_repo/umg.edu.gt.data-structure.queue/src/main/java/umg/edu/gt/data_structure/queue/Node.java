package umg.edu.gt.data_structure.queue;

/**
 * Nodo interno para la cola enlazada.
 * No es público para evitar exponer la estructura interna.
 */
class Node<T> {
    final T value;
    Node<T> next;

    Node(T value) {
        this.value = value;
    }
}
