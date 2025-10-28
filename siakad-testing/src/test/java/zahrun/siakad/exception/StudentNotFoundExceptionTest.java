package zahrun.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk StudentNotFoundException
 */
public class StudentNotFoundExceptionTest {

    @Test
    void testConstructorWithMessage() {
        StudentNotFoundException exception =
                new StudentNotFoundException("Mahasiswa tidak ditemukan");
        assertEquals("Mahasiswa tidak ditemukan", exception.getMessage());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        Throwable cause = new RuntimeException("Database error");
        StudentNotFoundException exception =
                new StudentNotFoundException("Data hilang", cause);

        assertEquals("Data hilang", exception.getMessage());
        assertEquals(cause, exception.getCause());
    }
}
