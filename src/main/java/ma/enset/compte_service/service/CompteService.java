package ma.enset.compte_service.service;

import ma.enset.compte_service.dtos.CompteRequestDTO;
import ma.enset.compte_service.dtos.CompteResponseDTO;

import java.util.List;

public interface CompteService {
    CompteResponseDTO addCompte(CompteRequestDTO compteDTO);
    CompteResponseDTO getCompte(String id);
    List<CompteResponseDTO> listComptes();
    CompteResponseDTO updateCompte(String id, CompteRequestDTO compteDTO);
    void deleteCompte(String id);
}