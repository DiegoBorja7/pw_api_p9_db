package ec.edu.uce.web.api.interfaces;

import java.util.List;

import ec.edu.uce.web.api.application.VehiculoService;
import ec.edu.uce.web.api.application.representation.LinkDTO;
import ec.edu.uce.web.api.application.representation.VehiculoRepresentation;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

@Path("/vehiculos")
public class VehiculoResource {
    @Inject
    private VehiculoService vehiculoService;

    @Context
    private UriInfo uriInfo;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<VehiculoRepresentation> verVehiculos() {
        return vehiculoService.verVehiculos().stream()
                .map(this::buildLinks)
                .toList();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response crearVehiculo(VehiculoRepresentation vehiculo) {
        try {
            VehiculoRepresentation nuevoVehiculo = vehiculoService.crearVehiculo(vehiculo);
            return Response.status(Response.Status.CREATED).entity(nuevoVehiculo).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response eliminarVehiculo(@PathParam("id") Long id) {
        try {
            vehiculoService.eliminarVehiculo(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).build();
        }
    }

    private VehiculoRepresentation buildLinks(VehiculoRepresentation vehiculoRepresentation) {

        String selfUri = uriInfo.getBaseUriBuilder()
                .path(VehiculoResource.class)
                .path(Long.toString(vehiculoRepresentation.getId()))
                .build()
                .toString();

        // URL para obtener todos los vehículos: /vehiculos
        String todosVehiculosUri = uriInfo.getBaseUriBuilder()
                .path(VehiculoResource.class)
                .build()
                .toString();

        vehiculoRepresentation.links = List.of(
                new LinkDTO("self", selfUri),
                new LinkDTO("all-vehicles", todosVehiculosUri));
        return vehiculoRepresentation;
    }

}
