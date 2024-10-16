package nl.hu.inno.hulp.data.cache.eventDTO;

import nl.hu.inno.hulp.data.readOnly.DTO.ProposalDTO;
import nl.hu.inno.hulp.domain.Proposal;
import nl.hu.inno.hulp.messaging.Event;


public class ProposalEventDTO {

    public enum EventType {
        ADDED,
        DELETED,
        UPDATED
    }

    private EventType event;
    private ProposalDTO proposalDTO;

    // Constructor
    public ProposalEventDTO(EventType event, ProposalDTO proposalDTO) {
        this.event = event;
        this.proposalDTO = proposalDTO;
    }

    // Getters and Setters
    public EventType getEvent() {
        return event;
    }

    public void setEvent(EventType event) {
        this.event = event;
    }

    public ProposalDTO getProposalDTO() {
        return proposalDTO;
    }

    public void setProposalDTO(ProposalDTO proposalDTO) {
        this.proposalDTO = proposalDTO;
    }

    // Convert ProposalDTO to Proposal
    public Proposal toProposal() {
        return new Proposal(
                proposalDTO.getVacancyId(),
                proposalDTO.getStudentName(),
                proposalDTO.getDescription(),
                proposalDTO.getStatus()
        );
    }

    @Override
    public String toString() {
        return "ProposalEventDTO{" +
                "event=" + event +
                ", proposalDTO=" + proposalDTO +
                '}';
    }
}

