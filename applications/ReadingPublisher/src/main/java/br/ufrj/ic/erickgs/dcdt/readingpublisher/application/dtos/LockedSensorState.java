package br.ufrj.ic.erickgs.dcdt.readingpublisher.application.dtos;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.entities.SensorState;

import java.util.concurrent.locks.Lock;

public record LockedSensorState(
        SensorState sensorState,
        Lock lock
) implements AutoCloseable {

    @Override
    public void close() {
        lock.unlock();
    }

}
