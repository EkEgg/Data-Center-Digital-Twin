package br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.interfaces;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.Sensor;

import java.util.Collection;

public interface ReadingPublicationService {
    void publish(Collection<Sensor> sensors);
}
