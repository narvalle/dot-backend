package dot.sv.core.shared.base.domain.pagination;

public record PageRequest(
    int offset,
    int limit) {
}