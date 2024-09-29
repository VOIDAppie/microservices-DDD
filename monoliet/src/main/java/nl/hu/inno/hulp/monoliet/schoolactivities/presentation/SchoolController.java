package nl.hu.inno.hulp.monoliet.schoolactivities.presentation;

import jakarta.validation.Valid;
import nl.hu.inno.hulp.monoliet.schoolactivities.application.DTO.InternshipTaskRequest;
import nl.hu.inno.hulp.monoliet.schoolactivities.application.DTO.InternshipTaskResponse;
import nl.hu.inno.hulp.monoliet.schoolactivities.application.DTO.StageRequest;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Activity;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Internship;
import nl.hu.inno.hulp.monoliet.schoolactivities.application.SchoolService;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.School;
import nl.hu.inno.hulp.monoliet.schoolactivities.application.DTO.SchoolDTO;
import nl.hu.inno.hulp.monoliet.schoolactivities.presentation.Response.BillResponse;
import nl.hu.inno.hulp.monoliet.schoolactivities.application.DTO.response.SchoolResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Validated
@RestController
@RequestMapping("/school")
public class SchoolController {

    private final SchoolService schoolService;

    // CRUD OPERATIONS

    @Autowired
    public SchoolController(SchoolService schoolService) {
        this.schoolService = schoolService;
    }

    @PostMapping
    public SchoolResponse createSchool(@Valid @RequestBody SchoolDTO dto) {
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
    public SchoolResponse getSchool(@PathVariable("id") Long id) {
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
    public SchoolResponse updateSchool(@PathVariable("id") Long id, @Valid @RequestBody SchoolDTO dto) {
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
    public void deleteSchool(@PathVariable("id") Long id) {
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
    public List<Activity> getActivitiesOfSchool(@PathVariable("id") Long id) {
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
    public List<Internship> getInternshipsOfSchool(@PathVariable("id") Long id) {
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
    public int countInternships(@PathVariable("id") Long id) {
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
    public BillResponse totalBillOfSchool(@PathVariable("id") Long id) {
        try {
            return this.schoolService.totalBillOfSchool(id);
        } catch (Exception exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    exception.getMessage()
            );
        }
    }
    @PostMapping("{id}/internship")
    public School addInternshipToStudent(@PathVariable Long id, @RequestBody StageRequest stageRequest) {
        try {
            return this.schoolService.addStageToStudent(id, stageRequest.getId());
        } catch (RuntimeException exception) {
            throw new ResponseStatusException(
                    HttpStatus.
                            NOT_FOUND,
                    exception.getMessage()
            );
        }
    }

    @PutMapping("{id}/internship")
    public School updateFlowDescriptionStudent(@PathVariable Long id, @RequestBody InternshipTaskRequest internshipTaskRequest) {
        try {
            return this.schoolService.updateFlowDescriptionStudent(
                    id,
                    internshipTaskRequest.getInternshipId(),
                    internshipTaskRequest.getFlowDescriptionStudent(),
                    internshipTaskRequest.getFlowDescriptionAssessor(),
                    internshipTaskRequest.getInternshipProgress()
            );
        } catch (RuntimeException exception) {
            throw new ResponseStatusException(
                    HttpStatus.
                            NOT_FOUND,
                    exception.getMessage()
            );
        }
    }

    @GetMapping("{id}/internship")
    public List<InternshipTaskResponse> getAllStudentInternships(@PathVariable Long id) {
        try {
            return this.schoolService.getAllInternships(id).stream()
                    .map(internship -> new InternshipTaskResponse(
                            internship.getNaam(),
                            internship.getDescription(),
                            internship.getFlowDescriptionStudent(),
                            internship.getFlowDescriptionAssessor(),
                            internship.getInternshipProgress()
                    )).collect(Collectors.toList());
        } catch (RuntimeException exception) {
            throw new ResponseStatusException(
                    HttpStatus.
                            NOT_FOUND,
                    exception.getMessage()
            );
        }
    }
}
