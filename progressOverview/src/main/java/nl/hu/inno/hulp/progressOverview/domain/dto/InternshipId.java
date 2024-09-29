package nl.hu.inno.hulp.progressOverview.domain.dto;

import jakarta.persistence.Embeddable;

@Embeddable
public record InternshipId(Long internshipId, Long StudentId) {
}
