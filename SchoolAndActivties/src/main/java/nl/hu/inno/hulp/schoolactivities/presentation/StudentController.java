package nl.hu.inno.hulp.schoolactivities.presentation;

import jakarta.validation.Valid;
import nl.hu.inno.hulp.schoolactivities.application.DTO.StudentDTO;
import nl.hu.inno.hulp.schoolactivities.application.DTO.response.StudentResponse;
import nl.hu.inno.hulp.schoolactivities.application.StudentService;
import nl.hu.inno.hulp.schoolactivities.rabbitmq.RabbitMQProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@Validated
@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    private final RabbitMQProducer rabbitMQProducer;

    // CRUD OPERATIONS

    public StudentController(StudentService studentService, RabbitMQProducer rabbitMQProducer) {
        this.studentService = studentService;
        this.rabbitMQProducer = rabbitMQProducer;
    }

    @PostMapping
    public StudentResponse createStudent(@Valid @RequestBody StudentDTO dto) {
        try {
            rabbitMQProducer.sendMessage("Student created");
            return this.studentService.createStudent(dto);
        } catch (Exception exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    exception.getMessage()
            );
        }
    }

    @GetMapping("/{id}")
    public StudentResponse getStudent(@PathVariable("id") Long id) {
        try {
            return this.studentService.getStudent(id);
        } catch (Exception exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    exception.getMessage()
            );
        }
    }

    @PutMapping("/{id}")
    public StudentResponse updateStudent(@PathVariable("id") Long id, @Valid @RequestBody StudentDTO dto) {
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
    public void deleteStudent(@PathVariable("id") Long id) {
        try {
            this.studentService.deleteStudent(id);
        } catch (Exception exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    exception.getMessage()
            );
        }
    }
}
