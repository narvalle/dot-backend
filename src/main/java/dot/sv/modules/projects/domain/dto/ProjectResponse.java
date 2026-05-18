package dot.sv.modules.projects.domain.dto;

import java.util.UUID;

public record ProjectResponse(UUID id,
    String name,
    String description) {

}
