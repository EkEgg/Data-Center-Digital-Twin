package br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.sources;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.Reading;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.interfaces.ReadingSource;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.interfaces.SensorStateService;

public class SensorStateReadingSource implements ReadingSource {

    private final String measurement;
    private final String sensor;
    private final SensorStateService sensorStateService;

    public SensorStateReadingSource(
            String sensor,
            String measurement,
            SensorStateService sensorStateService
    ) {
        this.sensor = sensor;
        this.measurement = measurement;
        this.sensorStateService = sensorStateService;
    }

    @Override
    public Reading generateReading() {
        return sensorStateService.get(measurement, sensor);
    }
}
