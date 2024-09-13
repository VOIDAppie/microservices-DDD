package nl.hu.inno.hulp.monoliet.school.application;

import jakarta.transaction.Transactional;
import nl.hu.inno.hulp.monoliet.Adress;
import nl.hu.inno.hulp.monoliet.school.data.SchoolRepository;
import nl.hu.inno.hulp.monoliet.school.domain.School;
import nl.hu.inno.hulp.monoliet.school.dto.SchoolDTO;
import nl.hu.inno.hulp.monoliet.school.exception.SchoolNotFoundException;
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

    public School createSchool(SchoolDTO dto) {
        Adress adress = new Adress(dto.streetName(), dto.streetNumber(), dto.city(), dto.country(), dto.postcode());
        School school = new School(dto.name(), adress);
        return this.schoolRepository.save(school);
    }

    public School getSchool(Long id) {
        return this.schoolRepository.findById(id)
                .orElseThrow(() -> new SchoolNotFoundException(id));
    }

    public School updateSchool(Long id, SchoolDTO dto) {
        School school = this.schoolRepository.findById(id)
                .orElseThrow(() -> new SchoolNotFoundException(id));

        Adress adress = school.getAdress();
        adress.updateAdress(dto.streetName(), dto.streetNumber(), dto.city(), dto.country(), dto.postcode());

        school.updateSchool(dto.name(), adress);
        return this.schoolRepository.save(school);
    }

    public void deleteSchool(Long id) {
        School school = this.schoolRepository.findById(id)
                .orElseThrow(() -> new SchoolNotFoundException(id));

        this.schoolRepository.delete(school);
    }

    public int countInternships(Long id) {
        School school = this.schoolRepository.findById(id)
                .orElseThrow(() -> new SchoolNotFoundException(id));

        return school.countInternships();
    }

}
