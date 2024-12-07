package nl.hu.inno.hulp.internship_aprovement_proces.data.external_repositories;

import nl.hu.inno.hulp.internship_aprovement_proces.application.response.ActivityResponse;

import java.util.Optional;

public interface ActivityServiceRepository {
     Optional<ActivityResponse> createActivity(String studentId, String action);
}
