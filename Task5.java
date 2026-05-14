import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class Task5 {

    private static final Logger logger =
            LoggerFactory.getLogger(Task5.class);

    public ValidationResult validate(Document doc) {

        try {

            if (doc == null) {

                // FIX: Use IllegalArgumentException for validation failure
                throw new IllegalArgumentException("Document is null");
            }

            String content = doc.extractContent();

            if (content == null || content.isEmpty()) {

                // FIX: Validation-specific exception handling
                throw new IllegalArgumentException("Empty content");
            }

            return runValidationRules(content);

        } catch (IllegalArgumentException e) {

            // FIX: Replaced printStackTrace with proper logger
            logger.warn("Validation failed: {}", e.getMessage());

            // FIX: Return failed ValidationResult instead of null
            return new ValidationResult(false);

        } catch (Exception e) {

            logger.error("Unexpected error during validation", e);

            return new ValidationResult(false);
        }
    }

    public void validateBatch(List<Document> docs) {

        for (Document doc : docs) {

            try {

                ValidationResult r = validate(doc);

                // FIX: Added null check before calling isValid()
                if (r != null && r.isValid()) {
                    saveResult(r);
                }

            } catch (Exception e) {

                // FIX: Removed silent exception swallowing
                logger.error("Error processing document in batch", e);
            }
        }
    }

    private ValidationResult runValidationRules(String content) {
        return new ValidationResult(true);
    }

    private void saveResult(ValidationResult r) {
    }
}
