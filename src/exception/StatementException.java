package exception;

public class StatementException extends MyException {
    public StatementException(String message) {
        super("Certain Statement Error occurred: "+message);
    }
}
