package nl.hu.inno.hulp.data.readOnly.interfaces;

import nl.hu.inno.hulp.data.readOnly.DTO.ProposalDTO;

import java.util.List;

public interface ReadOnlyProposalRepository {
    List<ProposalDTO> findAll();
}
