package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.sitespecification;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.Sensor;

import java.util.Collection;
import java.util.Objects;

public record ZoneSpecification(
        String id,
        Sensor temperatureSensor,
        String heatCapacityParameterName,
        String heatTransferFactorWithOutsideParameterName,
        double targetTemperature,
        RefrigeratorSpecification refrigerator,
        Collection<RackSpecification> racks
) {
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ZoneSpecification that = (ZoneSpecification) o;
        return Objects.equals(id, that.id());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
