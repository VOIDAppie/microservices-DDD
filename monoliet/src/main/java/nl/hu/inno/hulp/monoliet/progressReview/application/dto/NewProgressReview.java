package nl.hu.inno.hulp.monoliet.progressReview.application.dto;

import nl.hu.inno.hulp.monoliet.progressReview.domain.ProgressStatus;
import org.springframework.lang.NonNull;

import java.time.LocalDate;

public record NewProgressReview (
     @NonNull Long reviewerID,
     @NonNull Long internId,
     @NonNull Long internship,
     @NonNull LocalDate reviewDate,
     @NonNull ProgressStatus progressStatus,
     @NonNull String reviewDescription,
     Long ProgressLog
){}
