package nl.hu.inno.hulp.monoliet.school.presentation;

import nl.hu.inno.hulp.monoliet.school.application.SchoolService;
import nl.hu.inno.hulp.monoliet.school.dto.SchoolDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/school")
public class SchoolController {

    private final SchoolService schoolService;

    @Autowired
    public SchoolController(SchoolService schoolService) {
        this.schoolService = schoolService;
    }

    @PostMapping
    public SchoolDTO createSchool()
}
