package br.ufrj.ic.erickgs.dcdt.readingpublisher.application.applications;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.application.dtos.LockedSensorState;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.application.interfaces.SensorStateService;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.application.interfaces.SensorStateApplication;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.Sensor;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.entities.SensorState;
import org.springframework.stereotype.Service;

@Service
public class SensorStateApplicationImpl implements SensorStateApplication {

    private final SensorStateService sensorStateService;

    public SensorStateApplicationImpl(SensorStateService sensorStateService) {
        this.sensorStateService = sensorStateService;
    }

    @Override
    public void offerSample(Sensor sensor, double sample) {
        try (LockedSensorState lockedState = sensorStateService.getLockedSensorState(sensor)) {
            SensorState sensorState = lockedState.sensorState();
            sensorState.offer(sample);
        }
    }
}
