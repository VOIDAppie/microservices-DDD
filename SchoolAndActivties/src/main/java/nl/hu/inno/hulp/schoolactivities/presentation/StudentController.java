package nl.hu.inno.hulp.schoolactivities.presentation;

import jakarta.validation.Valid;
import nl.hu.inno.hulp.schoolactivities.application.DTO.StudentRequest;
import nl.hu.inno.hulp.schoolactivities.application.DTO.response.ActivityResponse;
import nl.hu.inno.hulp.schoolactivities.application.DTO.response.StudentResponse;
import nl.hu.inno.hulp.schoolactivities.application.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Validated
@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    // CRUD OPERATIONS


    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public StudentResponse createStudent(@Valid @RequestBody StudentRequest dto) {
        try {
            return this.studentService.createStudent(dto);
        } catch (Exception exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    exception.getMessage()
            );
        }
    }

    @GetMapping("/{id}")
    public StudentResponse getStudent(@PathVariable("id") String id) {
        try {
            return studentService.getStudent(id);
        } catch (Exception exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    exception.getMessage()
            );
        }
    }

    @PutMapping("/{id}")
    public StudentResponse updateStudent(@PathVariable("id") String id, @Valid @RequestBody StudentRequest dto) {
        try {
            return this.studentService.updateStudent(id, dto);
        } catch (Exception exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    exception.getMessage()
            );
        }
    }

    @DeleteMapping("{id}")
    public void deleteStudent(@PathVariable("id") String id) {
        try {
            this.studentService.deleteStudent(id);
        } catch (Exception exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    exception.getMessage()
            );
        }
    }

    @GetMapping("/{id}/activities")
    public List<ActivityResponse> getStudentActivities(@PathVariable("id") String id) {
        try {
            return this.studentService.getStudentActivities(id);
        } catch (Exception exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    exception.getMessage()
            );
        }
    }
}
