package br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.services;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.Sensor;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.interfaces.ReadingPublicationService;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.interfaces.SensorService;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class ReadingDomainService {

    private final SensorService sensorService;
    private final ReadingPublicationService readingPublicationService;

    public ReadingDomainService(
            SensorService sensorService,
            ReadingPublicationService readingPublicationService
    ) {
        this.sensorService = sensorService;
        this.readingPublicationService = readingPublicationService;
    }

    public void publish() {
        Collection<Sensor> sensorStates = sensorService.getSensors();
        readingPublicationService.publish(sensorStates);
    }

}
