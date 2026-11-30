package kr.ac.catholic.klifeos.core.exception;

public class AccountLinkRequiredException extends RuntimeException {
    public AccountLinkRequiredException(String message) {
        super(message);
    }
}
