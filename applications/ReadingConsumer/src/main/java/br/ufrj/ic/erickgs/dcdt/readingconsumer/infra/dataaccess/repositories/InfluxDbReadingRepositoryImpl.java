package br.ufrj.ic.erickgs.dcdt.readingconsumer.infra.dataaccess.repositories;

import br.ufrj.ic.erickgs.dcdt.readingconsumer.application.interfaces.ReadingRepository;
import br.ufrj.ic.erickgs.dcdt.readingconsumer.domain.dtos.Reading;
import br.ufrj.ic.erickgs.dcdt.readingconsumer.infra.dataaccess.mappings.InfluxDbMappings;
import com.influxdb.v3.client.InfluxDBClient;
import com.influxdb.v3.client.Point;
import org.springframework.stereotype.Repository;

@Repository
public class InfluxDbReadingRepositoryImpl implements ReadingRepository {

    private final InfluxDBClient influxDbClient;

    public InfluxDbReadingRepositoryImpl(InfluxDBClient influxDbClient) {
        this.influxDbClient = influxDbClient;
    }

    @Override
    public void write(Reading reading) {
        Point point = InfluxDbMappings.toPoint(reading);
        influxDbClient.writePoint(point);
    }
}
