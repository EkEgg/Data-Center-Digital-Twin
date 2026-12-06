package br.ufrj.ic.erickgs.dcdt.physicaltwin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class PhysicalTwinApplication {

    static void main(String[] args) {
        SpringApplication.run(PhysicalTwinApplication.class, args);
    }

}
