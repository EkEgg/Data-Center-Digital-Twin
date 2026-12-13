package br.ufrj.ic.erickgs.dcdt.actionconsumer.infra.externalservices.physicaltwin;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PhysicalTwinClientConfiguration {

    @Value("${physical-twin.url}")
    private String url;

    @Bean
    public PhysicalTwinClient makeReadingPublisherClient() {
        return new PhysicalTwinClient(url);
    }
}
