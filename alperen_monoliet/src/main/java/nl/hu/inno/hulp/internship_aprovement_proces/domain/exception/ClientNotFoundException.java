package nl.hu.inno.hulp.internship_aprovement_proces.domain.exception;

public class ClientNotFoundException extends RuntimeException {
    public ClientNotFoundException(String message) {
        super(message);
    }
}
