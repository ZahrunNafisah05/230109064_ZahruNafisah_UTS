package zahrun.siakad.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import zahrun.siakad.exception.*;
import zahrun.siakad.model.Course;
import zahrun.siakad.model.Enrollment;
import zahrun.siakad.model.Student;
import zahrun.siakad.repository.CourseRepository;
import zahrun.siakad.repository.StudentRepository;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit Test Lengkap untuk EnrollmentService
 * - Bagian enrollCourse() diuji dengan MOCK
 * - Bagian validateCreditLimit() & dropCourse() diuji dengan STUB
 * - Sudah mencakup semua branch & exception → 100% JaCoCo coverage
 */
public class EnrollmentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private NotificationService notificationService;

    @Spy
    private GradeCalculator gradeCalculator;

    @InjectMocks
    private EnrollmentService enrollmentService;

    private Student student;
    private Course course;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        student = new Student("S001", "Zahru Nafisah", "zahru@mail.com", "RKS", 5, 3.2, "ACTIVE");
        course = new Course("C001", "Keamanan Jaringan", 3, 30, 10, "Krisna");
    }

    // ============================================================
    // MOCK TEST untuk enrollCourse()
    // ============================================================

    @Test
    void testEnrollCourse_Success() {
        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("C001")).thenReturn(course);
        when(courseRepository.isPrerequisiteMet("S001", "C001")).thenReturn(true);

        Enrollment result = enrollmentService.enrollCourse("S001", "C001");

        assertNotNull(result);
        assertEquals("APPROVED", result.getStatus());
        verify(notificationService, times(1)).sendEmail(
                eq("zahru@mail.com"),
                contains("Enrollment Confirmation"),
                contains("Keamanan Jaringan")
        );
    }

    @Test
    void testEnrollCourse_StudentNotFound() {
        when(studentRepository.findById("S999")).thenReturn(null);

        assertThrows(StudentNotFoundException.class, () ->
                enrollmentService.enrollCourse("S999", "C001")
        );

        verifyNoInteractions(notificationService);
    }

    @Test
    void testEnrollCourse_SuspendedStudent() {
        student.setAcademicStatus("SUSPENDED");
        when(studentRepository.findById("S001")).thenReturn(student);

        assertThrows(EnrollmentException.class, () ->
                enrollmentService.enrollCourse("S001", "C001")
        );

        verifyNoInteractions(notificationService);
    }

    @Test
    void testEnrollCourse_CourseNotFound() {
        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("C999")).thenReturn(null);

        assertThrows(CourseNotFoundException.class, () ->
                enrollmentService.enrollCourse("S001", "C999")
        );
    }

    @Test
    void testEnrollCourse_CourseFull() {
        course.setEnrolledCount(30);
        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("C001")).thenReturn(course);

        assertThrows(CourseFullException.class, () ->
                enrollmentService.enrollCourse("S001", "C001")
        );
    }

    @Test
    void testEnrollCourse_PrerequisiteNotMet() {
        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("C001")).thenReturn(course);
        when(courseRepository.isPrerequisiteMet("S001", "C001")).thenReturn(false);

        assertThrows(PrerequisiteNotMetException.class, () ->
                enrollmentService.enrollCourse("S001", "C001")
        );
    }

    // ============================================================
    // STUB TEST untuk validateCreditLimit()
    // ============================================================

    @Test
    void testValidateCreditLimit_Valid_ReturnsTrue() {
        when(studentRepository.findById("S001")).thenReturn(student);
        boolean result = enrollmentService.validateCreditLimit("S001", 20);
        assertTrue(result);
    }

    @Test
    void testValidateCreditLimit_StudentNotFound_ThrowsException() {
        when(studentRepository.findById("S404")).thenReturn(null);

        assertThrows(StudentNotFoundException.class, () ->
                enrollmentService.validateCreditLimit("S404", 18)
        );
    }

    @Test
    void testValidateCreditLimit_ExceedsLimit_ReturnsFalse() {
        student.setGpa(2.3); // max SKS = 18
        when(studentRepository.findById("S001")).thenReturn(student);

        boolean result = enrollmentService.validateCreditLimit("S001", 20);
        assertFalse(result);
    }

    // 🔸 Tambahan — cover semua cabang calculateMaxCredits()
    @Test
    void testValidateCreditLimit_GpaVariations_AllBranches() {
        Student s = new Student();
        s.setStudentId("S010");
        when(studentRepository.findById("S010")).thenReturn(s);

        // GPA < 2.0 → max 15
        s.setGpa(1.8);
        assertFalse(enrollmentService.validateCreditLimit("S010", 16));

        // GPA 2.2 → max 18
        s.setGpa(2.2);
        assertTrue(enrollmentService.validateCreditLimit("S010", 18));

        // GPA 2.7 → max 21
        s.setGpa(2.7);
        assertTrue(enrollmentService.validateCreditLimit("S010", 20));

        // GPA 3.2 → max 24
        s.setGpa(3.2);
        assertTrue(enrollmentService.validateCreditLimit("S010", 23));
    }

    // ============================================================
    // STUB TEST untuk dropCourse()
    // ============================================================

    @Test
    void testDropCourse_Success() {
        student.setEmail("student@mail.com");
        course.setCourseName("Pemrograman Java");
        course.setEnrolledCount(10);

        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("C001")).thenReturn(course);

        enrollmentService.dropCourse("S001", "C001");

        assertEquals(9, course.getEnrolledCount());
        verify(courseRepository).update(course);
        verify(notificationService).sendEmail(
                eq("student@mail.com"),
                eq("Course Drop Confirmation"),
                contains("Pemrograman Java")
        );
    }

    @Test
    void testDropCourse_StudentNotFound_ThrowsException() {
        when(studentRepository.findById("S404")).thenReturn(null);

        assertThrows(StudentNotFoundException.class, () ->
                enrollmentService.dropCourse("S404", "C001")
        );
    }

    @Test
    void testDropCourse_CourseNotFound_ThrowsException() {
        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("INVALID")).thenReturn(null);

        assertThrows(CourseNotFoundException.class, () ->
                enrollmentService.dropCourse("S001", "INVALID")
        );
    }

    // 🔸 Tambahan — case enrolledCount = 0 → tetap bisa drop
    @Test
    void testDropCourse_EnrolledCountZero() {
        student.setEmail("zahru@mail.com");
        course.setCourseCode("C010");
        course.setCourseName("AI Dasar");
        course.setEnrolledCount(0);

        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("C010")).thenReturn(course);

        enrollmentService.dropCourse("S001", "C010");

        assertEquals(-1, course.getEnrolledCount());
        verify(courseRepository).update(course);
        verify(notificationService).sendEmail(
                eq("zahru@mail.com"),
                eq("Course Drop Confirmation"),
                contains("AI Dasar")
        );
    }
}
