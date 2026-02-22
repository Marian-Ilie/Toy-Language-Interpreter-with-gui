package exception;

public class ADTException extends MyException {
    public ADTException(String message) {
        super("Certain ADT error occurred: " + message);
    }
}
