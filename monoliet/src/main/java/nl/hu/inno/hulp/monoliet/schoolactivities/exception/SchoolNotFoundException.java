package nl.hu.inno.hulp.monoliet.schoolactivities.exception;

public class SchoolNotFoundException extends RuntimeException{

    public SchoolNotFoundException(Long id) {
        super("School with " + id + " not found.");
    }
}






