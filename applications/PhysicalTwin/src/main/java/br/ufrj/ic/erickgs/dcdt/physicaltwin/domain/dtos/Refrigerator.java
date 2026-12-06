package br.ufrj.ic.erickgs.dcdt.physicaltwin.domain.dtos;

import java.util.Objects;

public record Refrigerator(
        String id,
        double power
) {
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Refrigerator that = (Refrigerator) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
