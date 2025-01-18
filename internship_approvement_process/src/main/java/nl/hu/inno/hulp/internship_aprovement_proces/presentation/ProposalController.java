package nl.hu.inno.hulp.internship_aprovement_proces.presentation;

import nl.hu.inno.hulp.internship_aprovement_proces.application.ProposalService;
import nl.hu.inno.hulp.internship_aprovement_proces.application.publisher.ProposalPublisher;
import nl.hu.inno.hulp.internship_aprovement_proces.application.request.ApprovalRequest;
import nl.hu.inno.hulp.internship_aprovement_proces.application.request.ProposalRequest;
import nl.hu.inno.hulp.internship_aprovement_proces.application.request.SignatureRequest;
import nl.hu.inno.hulp.internship_aprovement_proces.application.response.ProposalResponse;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.ProposalForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/proposals")
public class ProposalController {
    private final ProposalService proposalService;

    @Autowired
    public ProposalController(ProposalService proposalService) {
        this.proposalService = proposalService;
    }

    @PostMapping()
    public ResponseEntity<ProposalResponse> submitProposal(@RequestBody ProposalRequest proposalRequest) {
        ProposalResponse proposalResponse = proposalService.submitProposal(proposalRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(proposalResponse);
    }

    @PutMapping("/{id}/approve")
    public ResponseEntity<ProposalResponse> approveProposal(@PathVariable String id,
                                                            @RequestBody ApprovalRequest approvalRequest) {
        ProposalResponse proposalResponse = proposalService.approveProposal(id, approvalRequest);
        return ResponseEntity.ok(proposalResponse);
    }

    @PutMapping("/{id}/reject")
    public ResponseEntity<ProposalResponse> rejectProposal(@PathVariable String id,
                                                           @RequestBody ApprovalRequest approvalRequest) {
        ProposalResponse proposalResponse = proposalService.rejectProposal(id, approvalRequest);
        return ResponseEntity.ok(proposalResponse);
    }

    @PutMapping("/{id}/sign")
    public ResponseEntity<ProposalResponse> signProposal(@PathVariable String id,
                                                         @RequestBody SignatureRequest signatureRequest) {
        ProposalResponse proposalResponse = proposalService.signProposal(id, signatureRequest);
        return ResponseEntity.ok(proposalResponse);
    }

    @GetMapping("/approved")
    public ResponseEntity<List<ProposalForm>> getAllApprovedProposals() {
        List<ProposalForm> logs = proposalService.getAllProposalLogs();
        return ResponseEntity.ok(logs);
    }

    @GetMapping("/all")
    public ResponseEntity<List<ProposalResponse>> getAllProposals() {
        List<ProposalResponse> logs = proposalService.getAllProposals();
        return ResponseEntity.ok(logs);
    }
}
