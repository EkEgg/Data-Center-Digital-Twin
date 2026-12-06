package br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.externalservices.readingpublisher;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ReadingPublisherConfiguration {

    @Value("${reading-publisher.url}")
    private String url;

    @Bean
    public ReadingPublisherClient makeReadingPublisherClient() {
        return new ReadingPublisherClient(url);
    }
}
