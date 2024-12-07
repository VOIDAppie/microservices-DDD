package nl.hu.inno.hulp.progressOverview.application.dto;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public record NewProgressLog(
        @NotNull String  internId,
        //@NotNull String  internship,
        //https://stackoverflow.com/questions/30871255/spring-boot-localdate-field-serialization-and-deserialization
        @JsonFormat(pattern = "dd-MM-yyyy")
        @DateTimeFormat(pattern = "dd-MM-yyyy")
        LocalDate logDate,
        @NotNull String internLog,
        @NotNull Integer hoursSpent
) {
}
