package br.ufrj.ic.erickgs.dcdt.readingpublisher.application.interfaces;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.application.dtos.LockedSensorState;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.Sensor;

import java.util.Collection;

public interface SensorStateService {
    Collection<Sensor> getRegisteredSensors();
    LockedSensorState getLockedSensorState(Sensor sensor);
}
