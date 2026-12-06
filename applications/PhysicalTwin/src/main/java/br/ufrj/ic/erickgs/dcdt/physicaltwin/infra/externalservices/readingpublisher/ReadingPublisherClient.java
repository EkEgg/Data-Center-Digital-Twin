package br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.externalservices.readingpublisher;

import br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.externalservices.readingpublisher.dtos.SampleOfferDto;
import org.springframework.web.client.RestClient;

public class ReadingPublisherClient {

    private final RestClient client;

    public ReadingPublisherClient(String baseUrl) {
        client = RestClient.create(baseUrl);
    }

    public void postSensorStateOffer(SampleOfferDto sampleOffer) {
        client.post()
                .uri("/sensor-states/offers")
                .body(sampleOffer)
                .retrieve()
                .toBodilessEntity();
    }
}
