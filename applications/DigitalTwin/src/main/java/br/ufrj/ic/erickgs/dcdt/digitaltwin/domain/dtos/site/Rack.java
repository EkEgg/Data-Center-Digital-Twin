package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.Sensor;

import java.util.Objects;

public record Rack(
        String id,
        double power,
        double recyclingFactor,
        double maxTemperature,
        double minTemperature
) {
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Rack that = (Rack) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}