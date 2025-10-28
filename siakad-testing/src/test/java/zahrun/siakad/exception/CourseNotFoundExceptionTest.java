package zahrun.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit Test biasa untuk class CourseNotFoundException
 */
public class CourseNotFoundExceptionTest {

    @Test
    void testConstructorWithMessage() {
        // Arrange
        String message = "Course not found";

        // Act
        CourseNotFoundException exception = new CourseNotFoundException(message);

        // Assert
        assertEquals(message, exception.getMessage());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        // Arrange
        String message = "Course missing";
        Throwable cause = new RuntimeException("Database connection error");

        // Act
        CourseNotFoundException exception = new CourseNotFoundException(message, cause);

        // Assert
        assertEquals(message, exception.getMessage());
        assertEquals(cause, exception.getCause());
    }
}
