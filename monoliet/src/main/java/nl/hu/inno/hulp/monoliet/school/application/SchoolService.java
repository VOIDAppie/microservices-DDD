package nl.hu.inno.hulp.monoliet.school.application;

import jakarta.transaction.Transactional;
import nl.hu.inno.hulp.monoliet.school.data.SchoolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

@Validated
@Service
@Transactional
public class SchoolService {

    private final SchoolRepository schoolRepository;

    @Autowired
    public SchoolService(SchoolRepository schoolRepository) {
        this.schoolRepository = schoolRepository;
    }

    public createSchool()

}
