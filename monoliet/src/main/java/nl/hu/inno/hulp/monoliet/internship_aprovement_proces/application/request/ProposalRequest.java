package nl.hu.inno.hulp.monoliet.internship_aprovement_proces.application.request;

import org.antlr.v4.runtime.misc.NotNull;

public record ProposalRequest(
        String title,
        String description,
        Long studentId
) {
}
