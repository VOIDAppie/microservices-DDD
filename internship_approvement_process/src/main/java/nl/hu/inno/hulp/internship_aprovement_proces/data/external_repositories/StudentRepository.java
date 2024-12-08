package nl.hu.inno.hulp.internship_aprovement_proces.data.external_repositories;

import nl.hu.inno.hulp.internship_aprovement_proces.domain.external_entities.Student;

import java.util.Optional;

public interface StudentRepository {

    Optional<Student> findStudentById(String id);


}
