package br.ufrj.ic.erickgs.dcdt.actionconsumer.infra.externalservices.physicaltwin;

import br.ufrj.ic.erickgs.dcdt.actionconsumer.infra.externalservices.physicaltwin.dtos.RefrigeratorPatchRequestDto;
import org.springframework.web.client.RestClient;

public class PhysicalTwinClient {

    private final RestClient client;

    public PhysicalTwinClient(String baseUrl) {
        client = RestClient.create(baseUrl);
    }

    public void patchRefrigerator(String refrigeratorId, RefrigeratorPatchRequestDto request) {
        client.patch()
                .uri("/refrigerators/" + refrigeratorId)
                .body(request)
                .retrieve()
                .toBodilessEntity();
    }
}
