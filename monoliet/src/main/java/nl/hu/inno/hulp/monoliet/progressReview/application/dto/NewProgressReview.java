package nl.hu.inno.hulp.monoliet.progressReview.application.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import nl.hu.inno.hulp.monoliet.progressReview.domain.ProgressStatus;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.lang.NonNull;

import java.time.LocalDate;

public record NewProgressReview (
     @NonNull Long reviewerID,
     @NonNull Long internId,
     @NonNull Long internship,
     @JsonFormat(pattern = "dd-MM-yyyy")
     @DateTimeFormat(pattern = "dd-MM-yyyy")
     LocalDate reviewDate,
     @NonNull ProgressStatus progressStatus,
     @NonNull String reviewDescription,
     Long ProgressLog
){}
