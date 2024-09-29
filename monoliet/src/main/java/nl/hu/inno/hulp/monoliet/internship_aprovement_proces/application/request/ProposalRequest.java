package nl.hu.inno.hulp.monoliet.internship_aprovement_proces.application.request;

public record ProposalRequest(
        String title,
        String description,
        Long studentId,
        Long internshipId
) {
}
