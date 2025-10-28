package zahrun.siakad.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk class Course (Model)
 * Menguji constructor, getter/setter, dan method addPrerequisite()
 */
public class CourseTest {

    private Course course;

    @BeforeEach
    void setUp() {
        course = new Course("C001", "Keamanan Jaringan", 3, 40, 30, "Dosen A");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("C001", course.getCourseCode());
        assertEquals("Keamanan Jaringan", course.getCourseName());
        assertEquals(3, course.getCredits());
        assertEquals(40, course.getCapacity());
        assertEquals(30, course.getEnrolledCount());
        assertEquals("Dosen A", course.getLecturer());
        assertNotNull(course.getPrerequisites(), "Daftar prasyarat seharusnya tidak null");
        assertTrue(course.getPrerequisites().isEmpty(), "Prasyarat awal harus kosong");
    }

    @Test
    void testSetters() {
        course.setCourseCode("C002");
        course.setCourseName("Analisis Malware");
        course.setCredits(4);
        course.setCapacity(50);
        course.setEnrolledCount(35);
        course.setLecturer("Dosen B");

        assertEquals("C002", course.getCourseCode());
        assertEquals("Analisis Malware", course.getCourseName());
        assertEquals(4, course.getCredits());
        assertEquals(50, course.getCapacity());
        assertEquals(35, course.getEnrolledCount());
        assertEquals("Dosen B", course.getLecturer());
    }

    @Test
    void testAddPrerequisite() {
        course.addPrerequisite("C000");
        assertEquals(1, course.getPrerequisites().size());
        assertTrue(course.getPrerequisites().contains("C000"));
    }

    @Test
    void testSetPrerequisites() {
        course.setPrerequisites(Arrays.asList("C101", "C102"));
        assertEquals(2, course.getPrerequisites().size());
        assertEquals("C101", course.getPrerequisites().get(0));
        assertEquals("C102", course.getPrerequisites().get(1));
    }

    @Test
    void testAddPrerequisiteWhenNullList() {
        // Simulasi kondisi prerequisites = null
        course.setPrerequisites(null);
        course.addPrerequisite("C500");
        assertNotNull(course.getPrerequisites());
        assertEquals(1, course.getPrerequisites().size());
        assertEquals("C500", course.getPrerequisites().get(0));
    }
    @Test
    void testDefaultConstructor() {
        Course emptyCourse = new Course(); // panggil constructor kosong
        assertNotNull(emptyCourse.getPrerequisites(), "Daftar prasyarat tidak boleh null");
        assertTrue(emptyCourse.getPrerequisites().isEmpty(), "Daftar prasyarat awal harus kosong");
    }

}
