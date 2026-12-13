package br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.dataaccess.repositories;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.dtos.Reading;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces.ReadingRepository;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.Sensor;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.dataaccess.mappings.InfluxDbMappings;
import com.influxdb.v3.client.InfluxDBClient;
import com.influxdb.v3.client.PointValues;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

@Repository
public class InfluxDbReadingRepositoryImpl implements ReadingRepository {

    private final InfluxDBClient influxDbClient;

    public InfluxDbReadingRepositoryImpl(InfluxDBClient influxDbClient) {
        this.influxDbClient = influxDbClient;
    }

    private Collection<Reading> getLatestReadingsOfMeasurement(
            String measurement,
            Collection<Sensor> sensors
    ) {
        Collection<String> queryParameterNames = IntStream.range(0, sensors.size())
                .boxed()
                .map(i -> "$x" + i)
                .toList();

        String query = String.format("""
                SELECT
                    sensor,
                    last_value(value ORDER BY time) AS value
                FROM %s
                WHERE sensor IN (%s)
                GROUP BY sensor
        """, measurement, String.join(", ", queryParameterNames));

        List<String> sensorTagsList = sensors.stream().map(Sensor::name).toList();

        Map<String, Object> queryParameters = IntStream.range(0, sensorTagsList.size())
                .boxed()
                .collect(Collectors.toMap(i -> "x" + i, sensorTagsList::get));

        try (Stream<PointValues> points = influxDbClient.queryPoints(query, queryParameters)) {
            return points.map(InfluxDbMappings::toReading).toList();
        }
    }

    @Override
    public Collection<Reading> getLatestTemperatureReadings(Collection<Sensor> sensors) {
        return getLatestReadingsOfMeasurement("temperature", sensors);
    }

    @Override
    public Collection<Reading> getLatestPowerReadings(Collection<Sensor> sensors) {
        return getLatestReadingsOfMeasurement("power", sensors);
    }
}
