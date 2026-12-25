
public class InvalidOptionException extends Exception {

    
    public InvalidOptionException() {
        super("Invalid menu option selected.");
    }

    public InvalidOptionException(String message) {
        super(message);
    }
}

