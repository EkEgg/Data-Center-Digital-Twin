package br.ufrj.ic.erickgs.dcdt.sensorpublisher;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.integration.annotation.IntegrationComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@IntegrationComponentScan
@EnableScheduling
public class SensorPublisherApplication {

    static void main(String[] args) {
        SpringApplication.run(SensorPublisherApplication.class, args);
    }

}
