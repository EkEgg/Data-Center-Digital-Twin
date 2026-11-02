package br.ufrj.ic.erickgs.dcdt.readingpublisher.application.interfaces;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.Reading;

public interface ReadingPublisher {
    void publish(Reading reading);
}
