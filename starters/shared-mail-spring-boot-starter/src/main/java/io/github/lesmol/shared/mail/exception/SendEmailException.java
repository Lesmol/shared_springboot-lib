package io.github.lesmol.shared.mail.exception;

/** Thrown when an email can't be rendered or sent. */
public class SendEmailException extends RuntimeException {

    public SendEmailException(String message) {
        super(message);
    }

    public SendEmailException(String message, Throwable cause) {
        super(message, cause);
    }
}
