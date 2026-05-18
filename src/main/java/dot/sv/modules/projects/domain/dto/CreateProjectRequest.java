package dot.sv.modules.projects.domain.dto;

import java.time.LocalDate;

public record CreateProjectRequest(String name,
    String description,
    LocalDate startDate,
    LocalDate endDate) {

}
