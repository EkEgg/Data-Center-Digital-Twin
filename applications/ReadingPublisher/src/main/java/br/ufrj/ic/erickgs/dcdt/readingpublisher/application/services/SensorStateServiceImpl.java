package br.ufrj.ic.erickgs.dcdt.readingpublisher.application.services;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.Reading;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.entities.SensorState;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.interfaces.SensorStateService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

@Service
public class SensorStateServiceImpl implements SensorStateService {

    private record SensorStateIdentifier (
            String measurement,
            String sensor
    ) { }

    private record SensorStateRecord (
            SensorState sensorState,
            Lock lock
    ) { }

    private final Map<SensorStateIdentifier, SensorStateRecord> sensorStateRecords = new HashMap<>();

    public SensorStateServiceImpl(Collection<SensorState> sensorStates) {
        for (SensorState sensorState : sensorStates) {

            SensorStateIdentifier identifier = new SensorStateIdentifier(
                    sensorState.measurement(),
                    sensorState.sensor()
            );

            SensorStateRecord record = new SensorStateRecord(
                    sensorState,
                    new ReentrantLock(true)
            );

            sensorStateRecords.put(identifier, record);
        }
    }

    @Override
    public void offer(String measurement, String sensor, double sample) {

        SensorStateIdentifier identifier = new SensorStateIdentifier(measurement, sensor);
        SensorStateRecord record = sensorStateRecords.getOrDefault(identifier, null);

        if (record == null) {
            throw new IllegalArgumentException("Sensor state does not exist.");
        }

        record.lock.lock();
        try {
            record.sensorState.offer(sample);
        } finally {
            record.lock.unlock();
        }
    }

    @Override
    public Reading get(String measurement, String sensor) {

        SensorStateIdentifier identifier = new SensorStateIdentifier(measurement, sensor);
        SensorStateRecord record = sensorStateRecords.getOrDefault(identifier, null);

        if (record == null) {
            throw new IllegalArgumentException("Sensor state does not exist.");
        }

        record.lock.lock();
        try {
            return record.sensorState.reading();
        } finally {
            record.lock.unlock();
        }
    }
}
