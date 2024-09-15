package nl.hu.inno.hulp.monoliet.schoolactivities.application;

import jakarta.transaction.Transactional;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Activity;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Adress;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Internship;
import nl.hu.inno.hulp.monoliet.schoolactivities.data.SchoolRepository;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.School;
import nl.hu.inno.hulp.monoliet.schoolactivities.dto.SchoolDTO;
import nl.hu.inno.hulp.monoliet.schoolactivities.exception.SchoolNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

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
        School school = this.getSchool(id);

        Adress adress = school.getAdress();
        adress.updateAdress(dto.streetName(), dto.streetNumber(), dto.city(), dto.country(), dto.postcode());

        school.updateSchool(dto.name(), adress);
        return this.schoolRepository.save(school);
    }

    public void deleteSchool(Long id) {
        School school = this.getSchool(id);

        this.schoolRepository.delete(school);
    }

    public List<Activity> getActivitiesOfSchool(Long schoolId) {
        School school = this.getSchool(schoolId);
        return school.getActivities();
    }

    public int countInternships(Long id) {
        School school = this.getSchool(id);

        return school.countInternships();
    }

    public List<Internship> getInternshipsOfSchool(Long id) {
        School school = this.getSchool(id);

        return school.getInternships();
    }

}
