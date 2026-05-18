package dot.sv.modules.projects;

import java.util.Optional;
import java.util.UUID;

import dot.sv.core.shared.base.domain.pagination.PageRequest;
import dot.sv.core.shared.base.domain.pagination.PageResponse;
import dot.sv.modules.projects.application.ProjectService;
import dot.sv.modules.projects.domain.Projects;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

@Path("/projects")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProjectController {
  private final ProjectService service;

  @Inject
  public ProjectController(ProjectService service) {
    this.service = service;
  }

  @GET
  public PageResponse<Projects> find(
      @QueryParam("offset") @DefaultValue("1") int offset,
      @QueryParam("limit") @DefaultValue("10") int limit) {
    return service.find(new PageRequest(offset, limit));
  }

  @GET
  @Path("/{id}")
  public Optional<Projects> findOneById(@PathParam("id") UUID id) {
    return service.findOneById(id);
  }

  @POST
  public Projects create(Projects project) {
    return service.create(project);
  }

  @PUT
  public Projects update(Projects project) {
    return service.update(project);
  }

  @PATCH
  @Path("/{id}")
  public void delete(@PathParam("id") UUID id) {
    service.remove(id);
  }
}
