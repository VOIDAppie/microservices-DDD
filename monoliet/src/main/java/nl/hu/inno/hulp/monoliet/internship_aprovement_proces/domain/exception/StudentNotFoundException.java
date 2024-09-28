package nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.exception;

public class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(String message) {
        super(message);
    }
}
