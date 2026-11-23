package br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.dataaccess.mappings;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.dtos.Reading;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.Sensor;
import com.influxdb.v3.client.PointValues;

import java.time.Instant;

public class InfluxDbMappings {

    public static Reading toReading(PointValues pointValues) {

        String sensorName = pointValues.getField("sensor", String.class);
        if (sensorName == null) {
            throw new IllegalArgumentException("sensor field of point may not be null.");
        }

        Double value = pointValues.getField("value", Double.class);
        if (value == null) {
            throw new IllegalArgumentException("value field of point may not be null.");
        }

        Number timeInNanoseconds = pointValues.getTimestamp();
        if (timeInNanoseconds == null) {
            throw new IllegalArgumentException("Timestamp of point may not be null.");
        }

        Instant time = Instant.ofEpochSecond(0, timeInNanoseconds.longValue());

        Sensor sensor = new Sensor(sensorName);
        return new Reading(sensor, value, time);
    }

}
