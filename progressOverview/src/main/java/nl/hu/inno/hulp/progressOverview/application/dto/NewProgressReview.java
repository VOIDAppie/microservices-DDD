package nl.hu.inno.hulp.progressOverview.application.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import nl.hu.inno.hulp.progressOverview.domain.ProgressStatus;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.lang.NonNull;

import java.time.LocalDate;

public record NewProgressReview (
     @NonNull String  reviewerID,
     @JsonFormat(pattern = "dd-MM-yyyy")
     @DateTimeFormat(pattern = "dd-MM-yyyy")
     LocalDate reviewDate,
     @NonNull ProgressStatus progressStatus,
     @NonNull String reviewDescription,
     String  ProgressLog
){}
