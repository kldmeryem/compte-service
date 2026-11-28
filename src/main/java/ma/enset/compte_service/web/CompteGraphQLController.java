package ma.enset.compte_service.web;

import lombok.AllArgsConstructor;
import ma.enset.compte_service.dtos.CompteRequestDTO;
import ma.enset.compte_service.dtos.CompteResponseDTO;
import ma.enset.compte_service.service.CompteService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@AllArgsConstructor
public class CompteGraphQLController {

    private CompteService compteService;

    @QueryMapping
    public List<CompteResponseDTO> allComptes() {
        return compteService.listComptes();
    }

    @QueryMapping
    public CompteResponseDTO compteById(@Argument String id) {
        return compteService.getCompte(id);
    }

    @MutationMapping
    public CompteResponseDTO addCompte(@Argument CompteRequestDTO compte) {
        return compteService.addCompte(compte);
    }

    @MutationMapping
    public CompteResponseDTO updateCompte(@Argument String id, @Argument CompteRequestDTO compte) {
        return compteService.updateCompte(id, compte);
    }

    @MutationMapping
    public Boolean deleteCompte(@Argument String id) {
        compteService.deleteCompte(id);
        return true;
    }
}