package umg.edu.gt.data_structure.queue;

/**
 * Excepción controlada para operaciones inválidas sobre una cola vacía.
 */
public class EmptyQueueException extends RuntimeException {
    public EmptyQueueException(String message) {
        super(message);
    }
}
