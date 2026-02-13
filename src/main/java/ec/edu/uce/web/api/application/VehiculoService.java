package ec.edu.uce.web.api.application;

import java.util.List;

import ec.edu.uce.web.api.application.representation.VehiculoRepresentation;
import ec.edu.uce.web.api.domain.Vehiculo;
import ec.edu.uce.web.api.infraestructure.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class VehiculoService {
    @Inject
    private VehiculoRepository vehiculoRepository;

    // Método para ver todos los vehículos
    public List<VehiculoRepresentation> verVehiculos() {
        List<Vehiculo> vehiculos = vehiculoRepository.listAll();
        return vehiculos.stream()
                .map(this::mapperToRepresentation)
                .toList();
    }

    // Método para crear un nuevo vehículo
    @Transactional
    public VehiculoRepresentation crearVehiculo(VehiculoRepresentation vehiculoRepresentation) {
        Vehiculo nuevoVehiculo = mapperToEntity(vehiculoRepresentation);
        vehiculoRepository.persist(nuevoVehiculo);
        return mapperToRepresentation(nuevoVehiculo);
    }

    // Método para eliminar un vehículo por su ID
    @Transactional
    public void eliminarVehiculo(Long id) {
        vehiculoRepository.deleteById(id);
    }

    private VehiculoRepresentation mapperToRepresentation(Vehiculo vehiculo) {
        VehiculoRepresentation representation = new VehiculoRepresentation();

        representation.setId(vehiculo.getId());
        representation.setMarca(vehiculo.getMarca());
        representation.setChasis(vehiculo.getChasis());
        representation.setFechaMatriculacion(vehiculo.getFechaMatriculacion());
        representation.setFechaFabricacion(vehiculo.getFechaFabricacion());

        return representation;
    }


    private Vehiculo mapperToEntity(VehiculoRepresentation vehiculoRepresentation) {
        Vehiculo vehiculo = new Vehiculo();

        // No establecer el ID para nuevos vehículos, la base de datos lo generará
        if (vehiculoRepresentation.getId() != null) {
            vehiculo.setId(vehiculoRepresentation.getId());
        }
        vehiculo.setMarca(vehiculoRepresentation.getMarca());
        vehiculo.setChasis(vehiculoRepresentation.getChasis());
        vehiculo.setFechaMatriculacion(vehiculoRepresentation.getFechaMatriculacion());
        vehiculo.setFechaFabricacion(vehiculoRepresentation.getFechaFabricacion());

        return vehiculo;
    }

}
