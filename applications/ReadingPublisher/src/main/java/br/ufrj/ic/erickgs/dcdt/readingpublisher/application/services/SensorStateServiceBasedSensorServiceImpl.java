package br.ufrj.ic.erickgs.dcdt.readingpublisher.application.services;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.application.interfaces.SensorStateService;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.Sensor;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.interfaces.SensorService;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class SensorStateServiceBasedSensorServiceImpl implements SensorService {

    private final SensorStateService sensorStateService;

    public SensorStateServiceBasedSensorServiceImpl(SensorStateService sensorStateService) {
        this.sensorStateService = sensorStateService;
    }

    @Override
    public Collection<Sensor> getSensors() {
        return sensorStateService.getRegisteredSensors();
    }
}
