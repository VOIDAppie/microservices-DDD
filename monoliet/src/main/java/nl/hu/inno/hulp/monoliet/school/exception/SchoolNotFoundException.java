package nl.hu.inno.hulp.monoliet.school.exception;

public class SchoolNotFoundException extends RuntimeException{

    public SchoolNotFoundException(Long id) {
        super("School with " + id + " not found.");
    }
}






