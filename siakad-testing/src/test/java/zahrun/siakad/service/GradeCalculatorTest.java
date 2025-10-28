package zahrun.siakad.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import zahrun.siakad.model.CourseGrade;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk GradeCalculator
 */
public class GradeCalculatorTest {

    private GradeCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new GradeCalculator();
    }

    // ====================================================
    // 🔹 TEST METHOD: calculateGPA()
    // ====================================================

    @Test
    @DisplayName("Hitung GPA dengan beberapa nilai grade yang valid")
    void testCalculateGPA_ValidGrades() {
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("MK001", 3, 4.0), // A
                new CourseGrade("MK002", 2, 3.0), // B
                new CourseGrade("MK003", 2, 2.0)  // C
        );
        double gpa = calculator.calculateGPA(grades);
        assertEquals(3.14, gpa, 0.01); // (4*3 + 3*2 + 2*2)/7 = 22/7 = 3.1428
    }

    @Test
    @DisplayName("Return 0.0 jika list kosong atau null")
    void testCalculateGPA_EmptyOrNull() {
        assertEquals(0.0, calculator.calculateGPA(Collections.emptyList()));
        assertEquals(0.0, calculator.calculateGPA(null));
    }

    @Test
    @DisplayName("Return 0.0 jika total SKS = 0")
    void testCalculateGPA_ZeroCredits() {
        List<CourseGrade> grades = List.of(new CourseGrade("MK001", 0, 4.0));
        assertEquals(0.0, calculator.calculateGPA(grades));
    }

    @Test
    @DisplayName("Throw exception jika grade point invalid (<0 atau >4.0)")
    void testCalculateGPA_InvalidGradePoint() {
        List<CourseGrade> invalidHigh = List.of(new CourseGrade("MK001", 3, 5.0));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateGPA(invalidHigh));

        List<CourseGrade> invalidLow = List.of(new CourseGrade("MK002", 3, -1.0));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateGPA(invalidLow));
    }

    // ====================================================
    // 🔹 TEST METHOD: determineAcademicStatus()
    // ====================================================

    @Test
    @DisplayName("Semester 1-2: ACTIVE jika GPA >= 2.0, PROBATION jika < 2.0")
    void testDetermineAcademicStatus_Semester1to2() {
        assertEquals("ACTIVE", calculator.determineAcademicStatus(2.0, 1));
        assertEquals("PROBATION", calculator.determineAcademicStatus(1.9, 2));
    }

    @Test
    @DisplayName("Semester 3-4: ACTIVE jika >=2.25, PROBATION jika 2.0-2.24, SUSPENDED jika <2.0")
    void testDetermineAcademicStatus_Semester3to4() {
        assertEquals("ACTIVE", calculator.determineAcademicStatus(2.3, 3));
        assertEquals("PROBATION", calculator.determineAcademicStatus(2.1, 4));
        assertEquals("SUSPENDED", calculator.determineAcademicStatus(1.9, 4));
    }

    @Test
    @DisplayName("Semester 5+: ACTIVE jika >=2.5, PROBATION jika 2.0-2.49, SUSPENDED jika <2.0")
    void testDetermineAcademicStatus_Semester5Plus() {
        assertEquals("ACTIVE", calculator.determineAcademicStatus(3.5, 5));
        assertEquals("PROBATION", calculator.determineAcademicStatus(2.2, 6));
        assertEquals("SUSPENDED", calculator.determineAcademicStatus(1.5, 8));
    }

    @Test
    @DisplayName("Throw exception jika GPA atau semester invalid")
    void testDetermineAcademicStatus_InvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> calculator.determineAcademicStatus(-1.0, 2));
        assertThrows(IllegalArgumentException.class, () -> calculator.determineAcademicStatus(4.5, 2));
        assertThrows(IllegalArgumentException.class, () -> calculator.determineAcademicStatus(3.0, 0));
    }

    // ====================================================
    // 🔹 TEST METHOD: calculateMaxCredits()
    // ====================================================

    @Test
    @DisplayName("Hitung maksimal SKS berdasarkan GPA")
    void testCalculateMaxCredits_ValidCases() {
        assertEquals(24, calculator.calculateMaxCredits(3.2));
        assertEquals(21, calculator.calculateMaxCredits(2.7));
        assertEquals(18, calculator.calculateMaxCredits(2.1));
        assertEquals(15, calculator.calculateMaxCredits(1.5));
    }

    @Test
    @DisplayName("Throw exception jika GPA invalid (<0 atau >4.0)")
    void testCalculateMaxCredits_InvalidGPA() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateMaxCredits(-0.1));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateMaxCredits(4.5));
    }
}
