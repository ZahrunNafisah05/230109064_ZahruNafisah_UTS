package zahrun.siakad.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk kelas Student
 */
public class StudentTest {

    @Test
    void testDefaultConstructorAndSetters() {
        Student student = new Student();

        student.setStudentId("230109064");
        student.setName("Zahru Nafisah");
        student.setEmail("zahru@example.com");
        student.setMajor("Rekayasa Keamanan Siber");
        student.setSemester(5);
        student.setGpa(3.85);
        student.setAcademicStatus("ACTIVE");

        assertEquals("230109064", student.getStudentId());
        assertEquals("Zahru Nafisah", student.getName());
        assertEquals("zahru@example.com", student.getEmail());
        assertEquals("Rekayasa Keamanan Siber", student.getMajor());
        assertEquals(5, student.getSemester());
        assertEquals(3.85, student.getGpa());
        assertEquals("ACTIVE", student.getAcademicStatus());
    }

    @Test
    void testParameterizedConstructor() {
        Student student = new Student(
                "230109064",
                "Zahru Nafisah",
                "zahru@example.com",
                "Rekayasa Keamanan Siber",
                5,
                3.85,
                "ACTIVE"
        );

        assertEquals("230109064", student.getStudentId());
        assertEquals("Zahru Nafisah", student.getName());
        assertEquals("zahru@example.com", student.getEmail());
        assertEquals("Rekayasa Keamanan Siber", student.getMajor());
        assertEquals(5, student.getSemester());
        assertEquals(3.85, student.getGpa());
        assertEquals("ACTIVE", student.getAcademicStatus());
    }
}
