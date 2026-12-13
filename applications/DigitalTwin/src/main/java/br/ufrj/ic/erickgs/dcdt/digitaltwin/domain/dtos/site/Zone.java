package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.Sensor;

import java.util.Collection;
import java.util.Objects;

public record Zone(
        String id,
        double temperature,
        double heatCapacity,
        double heatTransferFactorWithOutside,
        double targetTemperature,
        Refrigerator refrigerator,
        Collection<Rack> racks
) {
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Zone that = (Zone) o;
        return Objects.equals(id, that.id());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
