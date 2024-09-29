package nl.hu.inno.hulp.monoliet.progressReview.domain.dto;

import jakarta.persistence.Embeddable;

@Embeddable
public record InternshipId(Long internshipId, Long StudentId) {
}
