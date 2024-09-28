package nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.exception;

public class CommitteeMemberNotFoundException extends RuntimeException {
    public CommitteeMemberNotFoundException(String message) {
        super(message);
    }
}
