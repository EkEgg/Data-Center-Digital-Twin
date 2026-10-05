package br.ufrj.ic.erickgs.dcdt.readingconsumer.application.interfaces;

import br.ufrj.ic.erickgs.dcdt.readingconsumer.domain.dtos.Reading;

public interface ReadingRepository {
    void write(Reading reading);
}
