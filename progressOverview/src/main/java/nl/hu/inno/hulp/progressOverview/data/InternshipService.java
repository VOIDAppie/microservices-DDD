package nl.hu.inno.hulp.progressOverview.data;

import nl.hu.inno.hulp.progressOverview.data.dto.InternshipResponse;

import java.util.List;

public interface InternshipService {
    List<InternshipResponse> getAllInternships();
}
