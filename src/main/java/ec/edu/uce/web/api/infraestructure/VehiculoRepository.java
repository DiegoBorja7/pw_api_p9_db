package ec.edu.uce.web.api.infraestructure;

import ec.edu.uce.web.api.domain.Vehiculo;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class VehiculoRepository implements PanacheRepository<Vehiculo> {

}

