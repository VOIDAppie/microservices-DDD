package nl.hu.inno.hulp.data.readOnly.interfaces;

import nl.hu.inno.hulp.data.readOnly.DTO.StudentDTO;

public interface ReadOnlyStudentRepository {

    StudentDTO findStudentById(String studentId);
}
