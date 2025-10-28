package zahrun.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk CourseFullException
 */
public class CourseFullExceptionTest {

    @Test
    void testConstructorWithMessage() {
        CourseFullException exception =
                new CourseFullException("Kelas sudah penuh");
        assertEquals("Kelas sudah penuh", exception.getMessage());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        Throwable cause = new RuntimeException("Database error");
        CourseFullException exception =
                new CourseFullException("Tidak bisa menambah mahasiswa", cause);

        assertEquals("Tidak bisa menambah mahasiswa", exception.getMessage());
        assertEquals(cause, exception.getCause());
    }
}
