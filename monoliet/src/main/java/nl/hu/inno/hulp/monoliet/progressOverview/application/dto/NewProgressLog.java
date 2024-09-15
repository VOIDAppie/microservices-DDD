package nl.hu.inno.hulp.monoliet.progressOverview.application.dto;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public record NewProgressLog(
        @NotNull Long internId,
        @NotNull Long internship,
        //https://stackoverflow.com/questions/30871255/spring-boot-localdate-field-serialization-and-deserialization
        @JsonFormat(pattern = "dd-MM-yyyy")
        @DateTimeFormat(pattern = "dd-MM-yyyy")
        @NotBlank
        LocalDate logDate,
        @NotNull String internLog,
        @NotNull Integer hoursSpent
) {
}
