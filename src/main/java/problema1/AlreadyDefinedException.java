package problema1;

/**
 * Se lanza al intentar añadir a una palabra una definición que ya tiene.
 */
public class AlreadyDefinedException extends Exception {
    public AlreadyDefinedException(String message) {
        super(message);
    }
}
