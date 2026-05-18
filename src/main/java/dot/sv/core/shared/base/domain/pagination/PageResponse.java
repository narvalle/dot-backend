package dot.sv.core.shared.base.domain.pagination;

import java.util.List;

public record PageResponse<T>(
    List<T> data,
    Metadata metadata) {
}
