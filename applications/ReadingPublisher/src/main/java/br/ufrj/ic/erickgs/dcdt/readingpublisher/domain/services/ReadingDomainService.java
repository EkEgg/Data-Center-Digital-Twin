package br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.services;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.interfaces.ReadingPublicationService;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.interfaces.ReadingSource;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class ReadingDomainService {

    private final Collection<ReadingSource> readingSources;
    private final ReadingPublicationService readingPublicationService;

    public ReadingDomainService(
            Collection<ReadingSource> readingSources,
            ReadingPublicationService readingPublicationService
    ) {
        this.readingSources = readingSources;
        this.readingPublicationService = readingPublicationService;
    }

    public void publish() {
        readingPublicationService.publishFromSources(readingSources);
    }

}
