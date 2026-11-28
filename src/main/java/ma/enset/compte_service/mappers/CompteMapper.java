package ma.enset.compte_service.mappers;

import ma.enset.compte_service.dtos.CompteRequestDTO;
import ma.enset.compte_service.dtos.CompteResponseDTO;
import ma.enset.compte_service.entities.Compte;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class CompteMapper {

    private final ModelMapper modelMapper = new ModelMapper();

    public CompteResponseDTO fromCompte(Compte compte) {
        return modelMapper.map(compte, CompteResponseDTO.class);
    }

    public Compte fromRequestDTO(CompteRequestDTO dto) {
        return modelMapper.map(dto, Compte.class);
    }
}