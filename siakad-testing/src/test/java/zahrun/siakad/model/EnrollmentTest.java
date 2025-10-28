package zahrun.siakad.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit Test biasa untuk class Enrollment
 */
public class EnrollmentTest {

    @Test
    void testConstructorAndGetters() {
        LocalDateTime now = LocalDateTime.now();

        Enrollment enrollment = new Enrollment(
                "ENR001",
                "S001",
                "C001",
                now,
                "APPROVED"
        );

        assertEquals("ENR001", enrollment.getEnrollmentId());
        assertEquals("S001", enrollment.getStudentId());
        assertEquals("C001", enrollment.getCourseCode());
        assertEquals(now, enrollment.getEnrollmentDate());
        assertEquals("APPROVED", enrollment.getStatus());
    }

    @Test
    void testSettersAndGetters() {
        Enrollment enrollment = new Enrollment();
        LocalDateTime now = LocalDateTime.now();

        enrollment.setEnrollmentId("ENR002");
        enrollment.setStudentId("S002");
        enrollment.setCourseCode("C002");
        enrollment.setEnrollmentDate(now);
        enrollment.setStatus("PENDING");

        assertAll(
                () -> assertEquals("ENR002", enrollment.getEnrollmentId()),
                () -> assertEquals("S002", enrollment.getStudentId()),
                () -> assertEquals("C002", enrollment.getCourseCode()),
                () -> assertEquals(now, enrollment.getEnrollmentDate()),
                () -> assertEquals("PENDING", enrollment.getStatus())
        );
    }
}
