package zahrun.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit Test biasa untuk class PrerequisiteNotMetException
 */
public class PrerequisiteNotMetExceptionTest {

    @Test
    void testConstructorWithMessage() {
        // Arrange
        String message = "Prerequisite not met";

        // Act
        PrerequisiteNotMetException exception = new PrerequisiteNotMetException(message);

        // Assert
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        // Arrange
        String message = "Prerequisite missing";
        Throwable cause = new RuntimeException("Previous course not completed");

        // Act
        PrerequisiteNotMetException exception = new PrerequisiteNotMetException(message, cause);

        // Assert
        assertEquals(message, exception.getMessage());
        assertEquals(cause, exception.getCause());
    }
}
