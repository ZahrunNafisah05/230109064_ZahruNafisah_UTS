package zahrun.siakad.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk CourseGrade model class
 */
public class CourseGradeTest {

    @Test
    void testDefaultConstructorAndSetters() {
        CourseGrade grade = new CourseGrade();

        grade.setCourseCode("IF101");
        grade.setCredits(3);
        grade.setGradePoint(4.0);

        assertEquals("IF101", grade.getCourseCode());
        assertEquals(3, grade.getCredits());
        assertEquals(4.0, grade.getGradePoint());
    }

    @Test
    void testParameterizedConstructor() {
        CourseGrade grade = new CourseGrade("IF202", 2, 3.5);

        assertEquals("IF202", grade.getCourseCode());
        assertEquals(2, grade.getCredits());
        assertEquals(3.5, grade.getGradePoint());
    }
}
