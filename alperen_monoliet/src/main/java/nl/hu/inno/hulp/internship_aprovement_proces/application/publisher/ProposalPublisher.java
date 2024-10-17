package nl.hu.inno.hulp.internship_aprovement_proces.application.publisher;

import nl.hu.inno.hulp.internship_aprovement_proces.application.response.ProposalResponse;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.Proposal;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class ProposalPublisher {

    private RabbitTemplate rabbitTemplate;

    public ProposalPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    private enum ProposalEvent {
        ADD, UPDATE, DELETE
    }

    private record ProposalEventDTO(Long proposalId, ProposalEvent proposalEvent) {}

    public void publishSubmitProposal(ProposalResponse proposal) {
        this.rabbitTemplate.convertAndSend("ProposalExchange","ProposalKey", new ProposalEventDTO(proposal.proposalId(), ProposalEvent.ADD));
    }

    public void approveProposal(Proposal proposal) {

    }

    public void signProposal(Proposal proposal) {

    }
}
