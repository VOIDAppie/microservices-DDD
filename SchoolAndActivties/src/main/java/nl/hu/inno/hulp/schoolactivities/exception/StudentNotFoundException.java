package nl.hu.inno.hulp.schoolactivities.exception;

public class StudentNotFoundException extends RuntimeException{

    public StudentNotFoundException(String id) {
        super("Student with " + id + " not found.");
    }
}
