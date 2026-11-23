package br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.interfaces;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.Sensor;

import java.util.Collection;

public interface SensorService {
    Collection<Sensor> getSensors();
}
