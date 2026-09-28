package br.ufrj.ic.erickgs.dcdt.sensorpublisher.application.services;

import br.ufrj.ic.erickgs.dcdt.sensorpublisher.application.interfaces.ReadingPublisher;
import br.ufrj.ic.erickgs.dcdt.sensorpublisher.domain.dto.Reading;
import br.ufrj.ic.erickgs.dcdt.sensorpublisher.domain.interfaces.ReadingPublicationService;
import org.springframework.stereotype.Service;

@Service
public class ReadingPublicationServiceImpl implements ReadingPublicationService {

    private final ReadingPublisher readingPublisher;

    public ReadingPublicationServiceImpl(ReadingPublisher readingPublisher) {
        this.readingPublisher = readingPublisher;
    }

    @Override
    public void publish(Reading reading) {
        readingPublisher.publish(reading);
    }
}
