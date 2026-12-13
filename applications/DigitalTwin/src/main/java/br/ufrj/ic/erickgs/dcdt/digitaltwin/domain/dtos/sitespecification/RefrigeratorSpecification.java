package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.sitespecification;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.Actuator;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.Sensor;

import java.util.Objects;

public record RefrigeratorSpecification(
        String id,
        Sensor powerSensor,
        Actuator powerActuator,
        String effectFactorParameterName,
        double maxPower,
        double minPower
) {
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        RefrigeratorSpecification that = (RefrigeratorSpecification) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}

