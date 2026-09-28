package br.ufrj.ic.erickgs.dcdt.sensorpublisher.application.applications;

import br.ufrj.ic.erickgs.dcdt.sensorpublisher.domain.services.ReadingDomainService;
import org.springframework.stereotype.Service;

@Service
public class ReadingApplication {

    private final ReadingDomainService readingDomainService;

    public ReadingApplication(ReadingDomainService readingDomainService) {
        this.readingDomainService = readingDomainService;
    }

    public void outsource() {
        readingDomainService.outsource();
    }
}
