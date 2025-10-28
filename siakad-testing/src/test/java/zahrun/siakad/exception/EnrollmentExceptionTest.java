package zahrun.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit Test biasa untuk class EnrollmentException
 */
public class EnrollmentExceptionTest {

    @Test
    void testConstructorWithMessage() {
        // Arrange
        String message = "Enrollment failed";

        // Act
        EnrollmentException exception = new EnrollmentException(message);

        // Assert
        assertEquals(message, exception.getMessage());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        // Arrange
        String message = "Enrollment error occurred";
        Throwable cause = new RuntimeException("Database error");

        // Act
        EnrollmentException exception = new EnrollmentException(message, cause);

        // Assert
        assertEquals(message, exception.getMessage());
        assertEquals(cause, exception.getCause());
    }
}
