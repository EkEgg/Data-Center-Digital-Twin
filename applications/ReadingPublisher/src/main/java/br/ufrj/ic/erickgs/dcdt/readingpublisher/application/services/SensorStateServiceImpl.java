package br.ufrj.ic.erickgs.dcdt.readingpublisher.application.services;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.application.dtos.LockedSensorState;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.application.interfaces.SensorStateService;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.application.interfaces.SensorStateRepository;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.Sensor;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.entities.SensorState;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.interfaces.SensorService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

@Service
public class SensorStateServiceImpl implements SensorStateService {

    private final Map<Sensor, LockedSensorState> lockedSensorStatesBySensor;

    public SensorStateServiceImpl(SensorStateRepository sensorStateRepository) {
        Collection<SensorState> sensorStates = sensorStateRepository.getSensorStates();
        this.lockedSensorStatesBySensor = sensorStates.stream().collect(Collectors.toMap(
                SensorState::sensor,
                sensorState -> new LockedSensorState(sensorState, new ReentrantLock(true))
        ));
    }

    @Override
    public Collection<Sensor> getRegisteredSensors() {
        return lockedSensorStatesBySensor.keySet();
    }

    @Override
    public LockedSensorState getLockedSensorState(Sensor sensor) {
        LockedSensorState lockedSensorState = lockedSensorStatesBySensor.get(sensor);
        lockedSensorState.lock().lock();
        return lockedSensorState;
    }
}
