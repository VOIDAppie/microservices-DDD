package nl.hu.inno.hulp.progressOverview.presentation;

import nl.hu.inno.hulp.progressOverview.application.exception.InternLogNotFound;
import nl.hu.inno.hulp.progressOverview.application.exception.InternshipNotFound;
import nl.hu.inno.hulp.progressOverview.application.exception.ReviewerLogNotFound;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

//https://spring.io/blog/2013/11/01/exception-handling-in-spring-mvc
@ControllerAdvice
public class ControllerExceptionHandler {

    @ResponseStatus(
            value = HttpStatus.NOT_FOUND,
            reason = "internship not found"
    )
    @ExceptionHandler(InternshipNotFound.class)
    public void internshipNotFound(){
    }

    @ResponseStatus(
            value = HttpStatus.NOT_FOUND,
            reason = "intern log not found"
    )
    @ExceptionHandler(InternLogNotFound.class)
    public void internLogNotFound(){
    }

    @ResponseStatus(
            value = HttpStatus.NOT_FOUND,
            reason = "reviewer log not found"
    )
    @ExceptionHandler(ReviewerLogNotFound.class)
    public void reviewerLogNotFound(){
    }
}
