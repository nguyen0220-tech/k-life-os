package kr.ac.catholic.klifeos.core.exception;

public class ConcurrentOperationException extends RuntimeException {
    public ConcurrentOperationException(String s) {
        super(s);
    }
}
