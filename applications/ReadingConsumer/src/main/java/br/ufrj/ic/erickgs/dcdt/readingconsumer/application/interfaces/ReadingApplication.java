package br.ufrj.ic.erickgs.dcdt.readingconsumer.application.interfaces;

import br.ufrj.ic.erickgs.dcdt.readingconsumer.domain.dtos.Reading;

public interface ReadingApplication {
    void store(Reading reading);
}
