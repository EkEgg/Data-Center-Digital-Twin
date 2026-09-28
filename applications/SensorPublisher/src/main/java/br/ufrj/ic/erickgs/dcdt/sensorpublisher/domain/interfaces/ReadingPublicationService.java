package br.ufrj.ic.erickgs.dcdt.sensorpublisher.domain.interfaces;

import br.ufrj.ic.erickgs.dcdt.sensorpublisher.domain.dto.Reading;

public interface ReadingPublicationService {

    void publish(Reading reading);

}
