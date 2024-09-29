package nl.hu.inno.hulp.schoolactivities.exception;

public class StudentNotFoundException extends RuntimeException{

    public StudentNotFoundException(Long id) {
        super("Student with " + id + " not found.");
    }
}
