package br.ufrj.ic.erickgs.dcdt.readingconsumer.infra.dataaccess.configurations;

import com.influxdb.v3.client.InfluxDBClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InfluxDbConfiguration {

    @Value("${influxdb.host}")
    private String host;

    @Value("${influxdb.database}")
    private String database;

    @Bean
    public InfluxDBClient makeInfluxDbClient() {
        char[] authToken = {'n','o','a','u','t','h'};
        InfluxDBClient client = InfluxDBClient.getInstance(host, authToken, database);
        client.getServerVersion();
        return client;
    }

}
