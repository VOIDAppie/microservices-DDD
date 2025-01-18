package nl.hu.inno.hulp.internship_aprovement_proces.application.publisher;

import nl.hu.inno.hulp.internship_aprovement_proces.application.response.ProposalResponse;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class ProposalPublisher {

    private RabbitTemplate rabbitTemplate;

    public ProposalPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    private enum ProposalEvent {
        SUBMIT, APPROVE, SIGN
    }

    private record ProposalEventDTO(String proposalId, ProposalEvent proposalEvent) {}

    public void publishSubmitProposal(ProposalResponse proposal) {
        this.rabbitTemplate.convertAndSend("ProposalExchange","ProposalKey", new ProposalEventDTO(proposal.proposalId(), ProposalEvent.SUBMIT));
    }

    public void publishApproveProposal(ProposalResponse proposal) {
        this.rabbitTemplate.convertAndSend("ProposalExchange","ProposalKey", new ProposalEventDTO(proposal.proposalId(), ProposalEvent.APPROVE));
    }

    public void publishSignProposal(ProposalResponse proposal) {
        this.rabbitTemplate.convertAndSend("ProposalExchange","ProposalKey", new ProposalEventDTO(proposal.proposalId(), ProposalEvent.SIGN));

    }
}
