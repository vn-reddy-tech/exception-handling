package Kodnest;

class InvalidGraduationException extends Exception {
    public InvalidGraduationException(String message) {
        super(message);
    }
}

public class InvalidGraduationAgeException {
    public static void main(String[] args) {
        int studentAge = 16;

        try {
            checkGraduationAge(studentAge);
            System.out.println("Congratulations! You're eligible for graduation.");
        } catch (InvalidGraduationException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Program continues to run smoothly");
    }

    private static void checkGraduationAge(int studentAge) throws InvalidGraduationException {
        if (studentAge < 17) {
            throw new InvalidGraduationException("Sorry, you must be at least 17 years old.");
        }
    }
}
