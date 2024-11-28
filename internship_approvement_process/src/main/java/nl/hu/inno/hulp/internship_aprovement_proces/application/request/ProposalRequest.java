package nl.hu.inno.hulp.internship_aprovement_proces.application.request;

public record ProposalRequest(
        String title,
        String description,
        Long studentId,
        Long internshipId
) {
}
