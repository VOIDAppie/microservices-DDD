package nl.hu.inno.hulp.schoolactivities.data.interfaces;

import nl.hu.inno.hulp.schoolactivities.application.DTO.response.DetailledInternshipsOfSchoolResponse;
import nl.hu.inno.hulp.schoolactivities.domain.Internship;

import java.util.List;

public interface InternshipRepository {

    public List<Internship> getAllInternships();

    List<Internship> getAllInternshipsForSchool(String schoolId);

}
