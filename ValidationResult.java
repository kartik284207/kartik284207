public class ValidationResult {
    private boolean valid;
    private String message;

    public ValidationResult(boolean valid, String message) {
        this.valid = valid;
        this.message = message;
    }

    public static ValidationResult invalid(String message) {
        return new ValidationResult(false, message);
    }

    public static ValidationResult valid() {
        return new ValidationResult(true, null);
    }

    public boolean isValid() { return valid; }
    public String getMessage() { return message; }
}