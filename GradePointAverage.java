/* This program takes your percentage grade and not only does it tell you the letter grade for the class but it also tells you what your overall GPA will be
Author: Bradley Hancock
Email:Hancockfamily32@gmail.com
Last Modified: 2/4/2026
*/

import javax.swing.JOptionPane;

public class GradePointAverage {

    // Convert percentage to grade points
    public static int getGradePoints(double percentage) {
        int gradeRange = (int) percentage / 10;

        switch (gradeRange) {
            case 10:
            case 9:
                return 4;
            case 8:
                return 3;
            case 7:
                return 2;
            case 6:
                return 1;
            case 5:
            case 4:
            case 3:
            case 2:
            case 1:
            case 0:
                return 0;
            default:
                return -1;
        }
    }

    // Convert percentage to letter grade
    public static String getLetterGrade(double percentage) {
        if (percentage >= 90) return "A";
        else if (percentage >= 80) return "B";
        else if (percentage >= 70) return "C";
        else if (percentage >= 60) return "D";
        else return "F";
    }

    public static void main(String[] args) {

        int numClasses;
        double percentage;
        int gradePoints;
        int totalPoints = 0;

        numClasses = Integer.parseInt(
            JOptionPane.showInputDialog("How many classes do you have?")
        );

        StringBuilder report = new StringBuilder(); // stores all class grades

        for (int i = 1; i <= numClasses; i++) {
            String className = JOptionPane.showInputDialog("Enter the name of class " + i + ":");

            percentage = Double.parseDouble(
                JOptionPane.showInputDialog("Enter percentage grade for " + className + ":")
            );

            gradePoints = getGradePoints(percentage);

            if (gradePoints == -1) {
                JOptionPane.showMessageDialog(null, "Invalid percentage. Try again.");
                i--; // redo this class
                continue;
            }

            totalPoints += gradePoints;

            // Append class info to report
            report.append(className)
                  .append(": ")
                  .append(getLetterGrade(percentage))
                  .append(" (")
                  .append(gradePoints)
                  .append(" grade points)\n");
        }

        // GPA calculation
        double gpa = (double) totalPoints / numClasses;

        // Display full report with total points and GPA
        JOptionPane.showMessageDialog(
            null,
            report.toString() +
            "\nTotal Grade Points: " + totalPoints +
            "\nOverall GPA: " + String.format("%.2f", gpa),
            "GPA Calculator",
            JOptionPane.INFORMATION_MESSAGE
        );

        System.exit(0);
    }
}
