package nl.hu.inno.hulp.monoliet.school.presentation;

import jakarta.validation.Valid;
import nl.hu.inno.hulp.monoliet.school.application.SchoolService;
import nl.hu.inno.hulp.monoliet.school.dto.SchoolDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@Validated
@RestController
@RequestMapping("/school")
public class SchoolController {

    private final SchoolService schoolService;

    @Autowired
    public SchoolController(SchoolService schoolService) {
        this.schoolService = schoolService;
    }

    @PostMapping
    public void createSchool(@Valid @RequestBody SchoolDTO dto) {
        try {
            this.schoolService.createSchool(dto);
        } catch (Exception exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    exception.getMessage()
            );
        }
    }

}
