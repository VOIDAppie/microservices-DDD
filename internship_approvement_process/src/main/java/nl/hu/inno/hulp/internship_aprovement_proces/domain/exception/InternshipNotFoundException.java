package nl.hu.inno.hulp.internship_aprovement_proces.domain.exception;

public class InternshipNotFoundException extends RuntimeException {
    public InternshipNotFoundException(String message) {
        super(message);
    }
}
