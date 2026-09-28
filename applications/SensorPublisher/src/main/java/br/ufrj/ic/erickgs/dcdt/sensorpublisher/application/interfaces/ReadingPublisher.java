package br.ufrj.ic.erickgs.dcdt.sensorpublisher.application.interfaces;

import br.ufrj.ic.erickgs.dcdt.sensorpublisher.domain.dto.Reading;

public interface ReadingPublisher {

    void publish(Reading reading);

}
