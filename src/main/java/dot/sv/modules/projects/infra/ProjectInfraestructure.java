package dot.sv.modules.projects.infra;

import java.util.UUID;

import dot.sv.core.shared.base.infraestructure.BaseInfraestructure;
import dot.sv.modules.projects.domain.Projects;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProjectInfraestructure extends BaseInfraestructure<Projects, UUID> {

}
