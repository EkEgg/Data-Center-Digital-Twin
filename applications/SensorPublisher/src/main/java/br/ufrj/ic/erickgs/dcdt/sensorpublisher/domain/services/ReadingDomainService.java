package br.ufrj.ic.erickgs.dcdt.sensorpublisher.domain.services;

import br.ufrj.ic.erickgs.dcdt.sensorpublisher.domain.dto.Reading;
import br.ufrj.ic.erickgs.dcdt.sensorpublisher.domain.interfaces.ReadingGenerationService;
import br.ufrj.ic.erickgs.dcdt.sensorpublisher.domain.interfaces.ReadingPublicationService;
import org.springframework.stereotype.Service;

@Service
public class ReadingDomainService {

    private final ReadingGenerationService readingGenerationService;
    private final ReadingPublicationService readingPublicationService;

    public ReadingDomainService(
            ReadingGenerationService readingGenerationService,
            ReadingPublicationService readingPublicationService
    ) {
        this.readingGenerationService = readingGenerationService;
        this.readingPublicationService = readingPublicationService;
    }

    public void outsource() {
        Reading reading = readingGenerationService.generate();
        readingPublicationService.publish(reading);
    }

}
