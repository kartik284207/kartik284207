import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

// FIX: Document assumed existing domain model
public class Task5 {

    private static final Logger log = LoggerFactory.getLogger(Task5.class);

    public ValidationResult validate(Document doc) {
        try {
            if (doc == null) {
                log.warn("Validation failed: Document is null");
                return ValidationResult.invalid("Document is null");
            }

            String content = doc.extractContent();

            if (content == null || content.isEmpty()) {
                log.warn("Validation failed: Empty content");
                return ValidationResult.invalid("Empty content");
            }

            return runValidationRules(content);

        } catch (Exception e) {
            log.error("Unexpected error during validation", e);
            throw e;
        }
    }

    public void validateBatch(List<Document> docs) {
        for (Document doc : docs) {
            try {
                ValidationResult r = validate(doc);
                if (r != null && r.isValid()) {
                    saveResult(r);
                }
            } catch (Exception e) {
                log.error("Error processing document in batch", e);
            }
        }
    }

    private ValidationResult runValidationRules(String content) {
        return ValidationResult.valid();
    }

    private void saveResult(ValidationResult r) {}
}