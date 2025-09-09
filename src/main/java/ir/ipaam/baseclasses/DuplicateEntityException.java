package ir.ipaam.baseclasses;

public class DuplicateEntityException extends ServiceException {
    public DuplicateEntityException(String message) { super(message); }
    public DuplicateEntityException(String message, Throwable cause) { super(message, cause); }
}