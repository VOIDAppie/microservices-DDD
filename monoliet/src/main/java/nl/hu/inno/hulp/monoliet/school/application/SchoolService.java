package nl.hu.inno.hulp.monoliet.school.application;

import jakarta.transaction.Transactional;
import nl.hu.inno.hulp.monoliet.Adress;
import nl.hu.inno.hulp.monoliet.school.data.SchoolRepository;
import nl.hu.inno.hulp.monoliet.school.domain.School;
import nl.hu.inno.hulp.monoliet.school.dto.SchoolDTO;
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

    public void createSchool(SchoolDTO dto) {
        Adress adress = new Adress(dto.streetName(), dto.streetNumber(), dto.city(), dto.country(), dto.postcode());
        School school = new School(dto.name(), adress);
        this.schoolRepository.save(school);
    }

}
