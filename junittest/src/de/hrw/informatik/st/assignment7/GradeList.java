package de.hrw.informatik.st.assignment7;

import java.util.ArrayList;
import java.util.List;

/**
 * A manager of grades.
 */
public class GradeList {
    /** Internal list of grades */
    private List<Double> grades = new ArrayList<>();

    /**
     * Adds a grade to the list
     * @param grade grade
     * @throws IllegalArgumentException if grade is not valid
     */
    public void addGrade(Double grade) {
        if((grade < 1 || grade > 4) && grade != 5.0) {
            throw new IllegalArgumentException("Invalid grade.");
        }
        grades.add(grade);
    }

    /**
     * @return number of grades
     */
    public int getNumberOfGrades() {
        return grades.size();
    }

    /**
     * @return the best grade, or null if grade list is null
     */
    public Double getBestGrade() {
        if(grades.size() == 0) {
            return null;
        }
        Double bestGrade = null;
        for(Double grade : grades) {
            if(bestGrade == null || grade < bestGrade) {
                bestGrade = grade;
            }
        }
        return bestGrade;
    }
}