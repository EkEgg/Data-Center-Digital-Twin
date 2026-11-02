package br.ufrj.ic.erickgs.dcdt.digitaltwin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DigitalTwinApplication {

    static void main(String[] args) {
        SpringApplication.run(DigitalTwinApplication.class, args);
    }

}
