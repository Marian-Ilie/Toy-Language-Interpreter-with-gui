package exception;

public class ExpressionException extends MyException {
    public ExpressionException(String message) {
        super("Certain Expression Error occurred: "+message);
    }
}
