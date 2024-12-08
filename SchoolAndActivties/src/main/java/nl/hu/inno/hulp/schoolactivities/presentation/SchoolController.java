package nl.hu.inno.hulp.schoolactivities.presentation;

import jakarta.validation.Valid;
import nl.hu.inno.hulp.schoolactivities.application.DTO.SchoolRequest;
import nl.hu.inno.hulp.schoolactivities.application.DTO.response.ActivityResponse;
import nl.hu.inno.hulp.schoolactivities.application.DTO.response.DetailledInternshipsOfSchoolResponse;
import nl.hu.inno.hulp.schoolactivities.application.DTO.response.InternshipResponse;
import nl.hu.inno.hulp.schoolactivities.application.DTO.response.SchoolResponse;
import nl.hu.inno.hulp.schoolactivities.application.SchoolService;
import nl.hu.inno.hulp.schoolactivities.application.DetailledInternshipsOfSchoolService;
import nl.hu.inno.hulp.schoolactivities.application.DTO.response.BillResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Validated
@RestController
@RequestMapping("/school")
public class SchoolController {

    private final SchoolService schoolService;
    private final DetailledInternshipsOfSchoolService detailledInternshipsOfSchoolService;

    @Autowired
    public SchoolController(SchoolService schoolService, DetailledInternshipsOfSchoolService detailledInternshipsOfSchoolService) {
        this.schoolService = schoolService;
        this.detailledInternshipsOfSchoolService = detailledInternshipsOfSchoolService;
    }

    @PostMapping
    public SchoolResponse createSchool(@Valid @RequestBody SchoolRequest dto) {
        try {
            return this.schoolService.createSchool(dto);
        } catch (Exception exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    exception.getMessage()
            );
        }
    }

    @GetMapping("/{id}")
    public SchoolResponse getSchool(@PathVariable("id") String id) {
        try {
            return this.schoolService.getSchool(id);
        } catch (Exception exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    exception.getMessage()
            );
        }
    }

    @PutMapping("/{id}")
    public SchoolResponse updateSchool(@PathVariable("id") String id, @Valid @RequestBody SchoolRequest dto) {
        try {
            return this.schoolService.updateSchool(id, dto);
        } catch (Exception exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    exception.getMessage()
            );
        }
    }

    @DeleteMapping("{id}")
    public void deleteSchool(@PathVariable("id") String id) {
        try {
            this.schoolService.deleteSchool(id);
        } catch (Exception exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    exception.getMessage()
            );
        }
    }

    //

    @GetMapping("{id}/activities")
    public List<ActivityResponse> getActivitiesOfSchool(@PathVariable("id") String id) {
        try {
            return this.schoolService.getActivitiesOfSchool(id);
        } catch (Exception exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    exception.getMessage()
            );
        }
    }

    @GetMapping("{id}/internships")
    public List<InternshipResponse> getInternshipsOfSchool(@PathVariable("id") String id) {
        try {
            return this.schoolService.getInternshipsOfSchool(id);
        } catch (Exception exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    exception.getMessage()
            );
        }
    }

    @GetMapping("{id}/internships/amount")
    public int countInternships(@PathVariable("id") String id) {
        System.out.println("Count internship controller");
        try {
            return this.schoolService.countInternships(id);
        } catch (Exception exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    exception.getMessage()
            );
        }
    }

    @GetMapping("{id}/totalbill")
    public BillResponse totalBillOfSchool(@PathVariable("id") String id) {
        try {
            return this.schoolService.totalBillOfSchool(id);
        } catch (Exception exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    exception.getMessage()
            );
        }
    }

    @GetMapping("{id}/internships/details")
    public List<DetailledInternshipsOfSchoolResponse> getDetailledInternshipsOfSchool(@PathVariable("id") String id)
    {
        System.out.println("SchoolController");
        try {
            return this.detailledInternshipsOfSchoolService.getDetailledInternshipsOfSchool(id);
        } catch (Exception exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    exception.getMessage()
            );
        }
    }
}
