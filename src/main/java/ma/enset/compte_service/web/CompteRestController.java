package ma.enset.compte_service.web;

import lombok.AllArgsConstructor;
import ma.enset.compte_service.dtos.CompteRequestDTO;
import ma.enset.compte_service.dtos.CompteResponseDTO;
import ma.enset.compte_service.service.CompteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class CompteRestController {

    private CompteService compteService;

    @GetMapping("/comptes")
    public List<CompteResponseDTO> comptes() {
        return compteService.listComptes();
    }

    @GetMapping("/comptes/{id}")
    public CompteResponseDTO compte(@PathVariable String id) {
        return compteService.getCompte(id);
    }

    @PostMapping("/comptes")
    public CompteResponseDTO save(@RequestBody CompteRequestDTO dto) {
        return compteService.addCompte(dto);
    }

    @PutMapping("/comptes/{id}")
    public CompteResponseDTO update(@PathVariable String id, @RequestBody CompteRequestDTO dto) {
        return compteService.updateCompte(id, dto);
    }

    @DeleteMapping("/comptes/{id}")
    public void delete(@PathVariable String id) {
        compteService.deleteCompte(id);
    }
}