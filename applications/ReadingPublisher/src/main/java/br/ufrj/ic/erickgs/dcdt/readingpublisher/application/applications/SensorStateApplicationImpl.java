package br.ufrj.ic.erickgs.dcdt.readingpublisher.application.applications;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.application.interfaces.SensorStateApplication;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.interfaces.SensorStateService;
import org.springframework.stereotype.Service;

@Service
public class SensorStateApplicationImpl implements SensorStateApplication {

    private final SensorStateService sensorStateService;

    public SensorStateApplicationImpl(SensorStateService sensorStateService) {
        this.sensorStateService = sensorStateService;
    }

    @Override
    public void offer(String measurement, String sensor, double sample) {
        sensorStateService.offer(measurement, sensor, sample);
    }
}
