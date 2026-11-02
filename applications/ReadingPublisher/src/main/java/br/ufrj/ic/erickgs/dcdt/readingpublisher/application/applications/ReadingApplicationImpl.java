package br.ufrj.ic.erickgs.dcdt.readingpublisher.application.applications;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.application.interfaces.ReadingApplication;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.services.ReadingDomainService;
import org.springframework.stereotype.Service;

@Service
public class ReadingApplicationImpl implements ReadingApplication {

    private final ReadingDomainService readingDomainService;

    public ReadingApplicationImpl(ReadingDomainService readingDomainService) {
        this.readingDomainService = readingDomainService;
    }

    public void publish() {
        readingDomainService.publish();
    }
}
