package br.ufrj.ic.erickgs.dcdt.readingconsumer.application.applications;

import br.ufrj.ic.erickgs.dcdt.readingconsumer.application.interfaces.ReadingApplication;
import br.ufrj.ic.erickgs.dcdt.readingconsumer.domain.dtos.Reading;
import br.ufrj.ic.erickgs.dcdt.readingconsumer.domain.services.ReadingDomainService;
import org.springframework.stereotype.Component;

@Component
public class ReadingApplicationImpl implements ReadingApplication {

    private final ReadingDomainService readingDomainService;

    public ReadingApplicationImpl(ReadingDomainService readingDomainService) {
        this.readingDomainService = readingDomainService;
    }

    @Override
    public void store(Reading reading) {
        readingDomainService.store(reading);
    }
}
