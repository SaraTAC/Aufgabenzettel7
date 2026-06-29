package de.hrw.informatik.st.assignment7;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class GradeListTest {

    @Test
    void testAddValidGrade() {
        GradeList g = new GradeList();
        g.addGrade(1.0);
        g.addGrade(5.0);

        assertEquals(2, g.getNumberOfGrades());
    }

    @Test
    void testAddInvalidGrade() {
        GradeList g = new GradeList();

        assertThrows(IllegalArgumentException.class,
                () -> g.addGrade(0.5));
    }

    @Test
    void testGetNumberOfGrades_empty() {
        GradeList g = new GradeList();
        assertEquals(0, g.getNumberOfGrades());
    }

    @Test
    void testGetBestGrade_normal() {
        GradeList g = new GradeList();
        g.addGrade(2.0);
        g.addGrade(1.3);
        g.addGrade(3.0);

        assertEquals(1.3, g.getBestGrade());
    }

    @Test
    void testGetBestGrade_empty() {
        GradeList g = new GradeList();
        assertNull(g.getBestGrade());
    }

    @Test
    void testAddBoundaryGrades() {
        GradeList g = new GradeList();

        g.addGrade(1.0);
        g.addGrade(4.0);
        g.addGrade(5.0);

        assertEquals(3, g.getNumberOfGrades());
    }
}