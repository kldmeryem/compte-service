package ma.enset.compte_service.projections;

import ma.enset.compte_service.entities.Compte;
import org.springframework.data.rest.core.config.Projection;

@Projection(name = "mobile", types = Compte.class)
public interface CompteProjection1 {
    String getId();
    double getSolde();
}