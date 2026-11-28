package ma.enset.compte_service.service;

import lombok.AllArgsConstructor;
import ma.enset.compte_service.dtos.CompteRequestDTO;
import ma.enset.compte_service.dtos.CompteResponseDTO;
import ma.enset.compte_service.entities.Compte;
import ma.enset.compte_service.mappers.CompteMapper;
import ma.enset.compte_service.repositories.CompteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
@AllArgsConstructor
public class CompteServiceImpl implements CompteService {

    private CompteRepository compteRepository;
    private CompteMapper compteMapper;

    @Override
    public CompteResponseDTO addCompte(CompteRequestDTO compteDTO) {
        Compte compte = compteMapper.fromRequestDTO(compteDTO);
        compte.setId(UUID.randomUUID().toString());
        if (compte.getDateCreation() == null) {
            compte.setDateCreation(new Date());
        }
        Compte saved = compteRepository.save(compte);
        return compteMapper.fromCompte(saved);
    }

    @Override
    public CompteResponseDTO getCompte(String id) {
        Compte compte = compteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Compte " + id + " introuvable"));
        return compteMapper.fromCompte(compte);
    }

    @Override
    public List<CompteResponseDTO> listComptes() {
        return compteRepository.findAll().stream()
                .map(compteMapper::fromCompte)
                .toList();
    }

    @Override
    public CompteResponseDTO updateCompte(String id, CompteRequestDTO compteDTO) {
        Compte compte = compteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Compte " + id + " introuvable"));
        if (compteDTO.getSolde() != 0) compte.setSolde(compteDTO.getSolde());
        if (compteDTO.getDateCreation() != null) compte.setDateCreation(compteDTO.getDateCreation());
        if (compteDTO.getType() != null) compte.setType(compteDTO.getType());
        return compteMapper.fromCompte(compteRepository.save(compte));
    }

    @Override
    public void deleteCompte(String id) {
        compteRepository.deleteById(id);
    }
}