package nl.hu.inno.hulp.progressOverview.data;

import nl.hu.inno.hulp.progressOverview.domain.Internship;

import java.util.List;
import java.util.Optional;

public interface InternshipExternalService {
    List<Internship> getAllInternships();
    Optional<Internship> getInternshipById(String  internshipId);
}
