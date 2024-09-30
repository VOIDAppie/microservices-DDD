package nl.hu.inno.hulp.monoliet.progressOverview.domain.dto;

import jakarta.persistence.Embeddable;

@Embeddable
public record InternshipId(Long internshipId, Long StudentId) {
}
