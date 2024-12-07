package nl.hu.inno.hulp.internship_aprovement_proces.presentation;

import nl.hu.inno.hulp.internship_aprovement_proces.application.ProposalService;
import nl.hu.inno.hulp.internship_aprovement_proces.application.publisher.ProposalPublisher;
import nl.hu.inno.hulp.internship_aprovement_proces.application.request.ApprovalRequest;
import nl.hu.inno.hulp.internship_aprovement_proces.application.request.ProposalRequest;
import nl.hu.inno.hulp.internship_aprovement_proces.application.request.SignatureRequest;
import nl.hu.inno.hulp.internship_aprovement_proces.application.response.ProposalResponse;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.Proposal;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.ProposalForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/proposals")
public class ProposalController {
    @Autowired
    private ProposalService proposalService;
    private ProposalPublisher proposalPublisher;

    public ProposalController(ProposalPublisher proposalPublisher) {
        this.proposalPublisher = proposalPublisher;
    }

    //https://www.baeldung.com/spring-response-entity looked up how the ResponseEntity class actually works
    @PostMapping()
    public ResponseEntity<ProposalResponse> submitProposal(@RequestBody ProposalRequest proposalRequest) {
        ProposalResponse proposalResponse = proposalService.submitProposal(proposalRequest);
        this.proposalPublisher.publishSubmitProposal(proposalResponse);
        return ResponseEntity.status(HttpStatus.CREATED).body(proposalResponse);
    }

    //https://www.baeldung.com/spring-pathvariable tutorial for the pathvariable
    @PutMapping("/{id}/approve")
    public ResponseEntity<ProposalResponse> approveProposal(@PathVariable String id,
                                                            @RequestBody ApprovalRequest approvalRequest) {
        ProposalResponse proposalResponse = proposalService.approveProposal(id, approvalRequest);
        return ResponseEntity.ok(proposalResponse);
    }

    @PutMapping("/{id}/sign")
    public ResponseEntity<ProposalResponse> signProposal(@PathVariable String id,
                                                         @RequestBody SignatureRequest signatureRequest) {
        ProposalResponse proposalResponse = proposalService.signProposal(id, signatureRequest);
        return ResponseEntity.ok(proposalResponse);
    }

    @GetMapping("/logs")
    public ResponseEntity<List<ProposalForm>> getAllProposalLogs() {
        List<ProposalForm> logs = proposalService.getAllProposalLogs();
        return ResponseEntity.ok(logs);
    }

    @GetMapping("/alllogs")
    public ResponseEntity<List<ProposalResponse>> getAllProposals() {
        List<ProposalResponse> logs = proposalService.getAllProposals();
        return ResponseEntity.ok(logs);
    }

}
