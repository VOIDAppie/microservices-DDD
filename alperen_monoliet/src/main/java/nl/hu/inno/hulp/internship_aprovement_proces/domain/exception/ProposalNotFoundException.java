package nl.hu.inno.hulp.internship_aprovement_proces.domain.exception;

public class ProposalNotFoundException extends RuntimeException {
    public ProposalNotFoundException(String message) {
        super(message);
    }
}
