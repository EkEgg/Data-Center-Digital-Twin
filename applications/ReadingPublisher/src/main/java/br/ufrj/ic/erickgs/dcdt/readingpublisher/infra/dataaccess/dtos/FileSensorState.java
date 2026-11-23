package br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.dataaccess.dtos;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.Sensor;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;

public class FileSensorState {

    private final Sensor sensor;
    private final FileSensorStateParameters parameters = new FileSensorStateParameters();

    @JsonSetter(nulls = Nulls.FAIL)
    private final Double initialValue = null;

    public FileSensorState(Sensor sensor) {
        this.sensor = sensor;
    }

    public Sensor getSensor() {
        return sensor;
    }

    public FileSensorStateParameters getParameters() {
        return parameters;
    }

    public Double getInitialValue() {
        return initialValue;
    }
}
