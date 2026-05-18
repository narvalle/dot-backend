package dot.sv.modules.stages;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import dot.sv.core.shared.base.domain.pagination.PageRequest;
import dot.sv.core.shared.base.domain.pagination.PageResponse;
import dot.sv.modules.stages.application.StageService;
import dot.sv.modules.stages.domain.Stages;
import dot.sv.modules.stages.domain.dto.CreateStageRequest;
import dot.sv.modules.stages.domain.dto.StageResponse;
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

@Path("/stages")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class StageController {
  private final StageService service;

  @Inject
  public StageController(StageService service) {
    this.service = service;
  }

  @GET
  public PageResponse<Stages> find(
      @QueryParam("page") @DefaultValue("1") int page,
      @QueryParam("pageSize") @DefaultValue("10") int pageSize) {
    return service.find(new PageRequest(page, pageSize));
  }

  @GET
  @Path("/{id}")
  public Optional<Stages> findOneById(@PathParam("id") UUID id) {
    return service.findOneById(id);
  }

  @GET
  @Path("/project/{id}")
  public List<Stages> findByProjectId(@PathParam("id") UUID id) {
    return service.findByProjectId(id);
  }

  @POST
  public StageResponse create(CreateStageRequest stage) {
    return service.create(stage);
  }

  @PUT
  public Stages update(Stages stage) {
    return service.update(stage);
  }

  @PATCH
  @Path("/{id}")
  public void delete(@PathParam("id") UUID id) {
    service.remove(id);
  }
}
