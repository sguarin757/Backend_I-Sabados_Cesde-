package Application;

import java.util.ArrayList;
import java.util.List;

public class Main {

    final static int CURRENT_YEAR = 2026;

    public static void main(String[] args) {

        final String GREETING_MESSAGE = "Hello, World!";

        String[] nameStudents = {"Alice", "Bob", "Charlie", "Diana", "Ethan"};
        int[] birthYears = {2000, 1998, 2002, 1999, 2001};

        showMessage(GREETING_MESSAGE);
        listStudents(nameStudents, fillAgeList(birthYears));

    }

    static void showMessage(String message) {
        System.out.println(message);
    }

    static int calculateAge(int birthYear) {
        return CURRENT_YEAR - birthYear;
    }

    static List<Integer> fillAgeList(int[] birthYears) {
        List<Integer> ageStudentsList = new ArrayList<>();
        for (int birthYear : birthYears) {
            int age = calculateAge(birthYear);
            ageStudentsList.add(age);
        }
        return ageStudentsList;
    }

    static void listStudents(String[] namesStudents, List<Integer> agesStudents) {
        showMessage("List of students and their ages:");
        for (int i = 0; i < namesStudents.length; i++) {
            showMessage(namesStudents[i] + " - " + agesStudents.get(i) + " years old");
        }
    }

}


