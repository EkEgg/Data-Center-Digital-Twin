package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.Actuator;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.Sensor;

import java.util.Objects;

public record Refrigerator(
        String id,
        double power,
        double maxPower,
        double minPower,
        double effectFactor,
        Actuator powerActuator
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

