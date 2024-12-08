package nl.hu.inno.hulp.progressOverview.data;

import nl.hu.inno.hulp.progressOverview.domain.Internship;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

//@Primary
@Component
public class InternshipExternalServiceDummy implements InternshipExternalService {

    @Override
    public List<Internship> getAllInternships() {
        return List.of(
                new Internship("1", "1"),
                new Internship("2", "2")
        );
    }

    @Override
    public Optional<Internship> getInternshipById(String  internshipId) {
        if (internshipId.equals("1")) {
            return Optional.of(new Internship("1", "1"));
        } else if (internshipId.equals("2")) {
            return Optional.of(new Internship("2", "2"));

        }
        return Optional.empty();
    }
}
