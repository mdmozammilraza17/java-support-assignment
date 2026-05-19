import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class Task5 {

    private static final Logger logger = LoggerFactory.getLogger(Task5.class);

    public ValidationResult validate(Document doc) {
        try {

            if (doc == null) {
                throw new IllegalArgumentException("Document is null");
                // FIX: use specific exception instead of RuntimeException for expected validation failure
            }

            String content = doc.extractContent();

            if (content == null || content.isEmpty()) {
                throw new IllegalArgumentException("Empty content");
                // FIX: handle null + empty check to avoid NullPointerException and improve validation clarity
            }

            return runValidationRules(content);

        } catch (IllegalArgumentException e) {
            // FIX: expected validation failures should be logged as WARN, not stacktrace spam
            logger.warn("Validation failed: {}", e.getMessage());
            return new ValidationResult(false);

        } catch (Exception e) {
            // FIX: unexpected errors should be logged as ERROR with stacktrace
            logger.error("Unexpected error during validation", e);
            return new ValidationResult(false);
        }
    }

    public void validateBatch(List<Document> docs) {

        if (docs == null) {
            logger.warn("Document list is null");
            return;
            // FIX: avoid NullPointerException in loop
        }

        for (Document doc : docs) {

            try {
                ValidationResult r = validate(doc);

                if (r != null && r.isValid()) {
                    // FIX: null check added to avoid NullPointerException from validate()
                    saveResult(r);
                }

            } catch (Exception e) {
                // FIX: do not silently swallow exceptions, log them properly
                logger.error("Batch validation failed for document", e);
            }
        }
    }

    // assumed existing methods
    private ValidationResult runValidationRules(String content) {
        return new ValidationResult(true);
    }

    private void saveResult(ValidationResult r) {
        // existing logic
    }
}