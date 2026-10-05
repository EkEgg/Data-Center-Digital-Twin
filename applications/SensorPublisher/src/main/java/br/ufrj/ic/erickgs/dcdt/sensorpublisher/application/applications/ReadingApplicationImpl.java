package br.ufrj.ic.erickgs.dcdt.sensorpublisher.application.applications;

import br.ufrj.ic.erickgs.dcdt.sensorpublisher.application.interfaces.ReadingApplication;
import br.ufrj.ic.erickgs.dcdt.sensorpublisher.domain.services.ReadingDomainService;
import org.springframework.stereotype.Service;

@Service
public class ReadingApplicationImpl implements ReadingApplication {

    private final ReadingDomainService readingDomainService;

    public ReadingApplicationImpl(ReadingDomainService readingDomainService) {
        this.readingDomainService = readingDomainService;
    }

    public void outsource() {
        readingDomainService.outsource();
    }
}
