package br.ufrj.ic.erickgs.dcdt.readingpublisher.application.interfaces;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.entities.SensorState;

import java.util.Collection;

public interface SensorStateRepository {
    Collection<SensorState> getSensorStates();
}
