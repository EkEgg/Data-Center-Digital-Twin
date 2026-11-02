package br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.dataaccess.repositories;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.entities.site.Aisle;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.entities.site.Rack;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.entities.site.Site;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.SiteStateRepository;
import com.influxdb.v3.client.InfluxDBClient;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

@Repository
public class InfluxDbSiteStateRepositoryImpl implements SiteStateRepository {

    private final InfluxDBClient influxDbClient;

    public InfluxDbSiteStateRepositoryImpl(InfluxDBClient influxDbClient) {
        this.influxDbClient = influxDbClient;
    }

    @Override
    public Site getLatestSiteState() {

        String sql = """
                SELECT DISTINCT ON (sensor)
                    sensor, value
                FROM humidity
                WHERE sensor IN ('sine-0', 'sine-1', 'sine-2', 'sine-3', 'sine-4')
                ORDER BY sensor, time DESC;
        """;

        Map<String, Double> temperatureBySensor = new HashMap<>();

        try (Stream<Object[]> rows = influxDbClient.query(sql)) {
            rows.forEach((row) -> {

                String sensor = String.valueOf(row[0]);
                double value = (double) row[1];

                temperatureBySensor.put(sensor, value);
            });
        }

        Rack[] racks = {
                new Rack(temperatureBySensor.getOrDefault("sine-0", null)),
                new Rack(temperatureBySensor.getOrDefault("sine-1", null)),
                new Rack(temperatureBySensor.getOrDefault("sine-2", null)),
                new Rack(temperatureBySensor.getOrDefault("sine-3", null)),
                new Rack(temperatureBySensor.getOrDefault("sine-4", null))
        };

        Aisle aisle = new Aisle(racks);

        return new Site(aisle);
    }
}
