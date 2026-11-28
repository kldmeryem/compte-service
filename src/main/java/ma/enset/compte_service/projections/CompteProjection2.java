package ma.enset.compte_service.projections;

import ma.enset.compte_service.entities.Compte;
import ma.enset.compte_service.entities.TypeCompte;
import org.springframework.data.rest.core.config.Projection;

@Projection(name = "web", types = Compte.class)
public interface CompteProjection2 {
    String getId();
    double getSolde();
    TypeCompte getType();
}