package br.ufrj.ic.erickgs.dcdt.sensorpublisher.application.services;

import br.ufrj.ic.erickgs.dcdt.sensorpublisher.application.interfaces.ReadingPublisher;
import br.ufrj.ic.erickgs.dcdt.sensorpublisher.domain.dto.Reading;
import br.ufrj.ic.erickgs.dcdt.sensorpublisher.domain.interfaces.ReadingPublicationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ReadingPublicationServiceImpl implements ReadingPublicationService {

    private final ReadingPublisher readingPublisher;
    private final Logger logger = LoggerFactory.getLogger(ReadingPublicationServiceImpl.class);

    public ReadingPublicationServiceImpl(ReadingPublisher readingPublisher) {
        this.readingPublisher = readingPublisher;
    }

    @Override
    public void publish(Reading reading) {
        logger.info("Publishing reading for time {}.", reading.time());
        readingPublisher.publish(reading);
    }
}
