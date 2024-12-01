package nl.hu.inno.hulp.schoolactivities.exception;

public class SchoolNotFoundException extends RuntimeException{

    public SchoolNotFoundException(String id) {
        super("School with " + id + " not found.");
    }
}






