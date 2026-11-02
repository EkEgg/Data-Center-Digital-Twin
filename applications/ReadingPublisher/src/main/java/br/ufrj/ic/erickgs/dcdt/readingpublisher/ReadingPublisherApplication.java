package br.ufrj.ic.erickgs.dcdt.readingpublisher;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ReadingPublisherApplication {

    static void main(String[] args) {
        SpringApplication.run(ReadingPublisherApplication.class, args);
    }

}
