package br.ufrj.ic.erickgs.dcdt.readingconsumer.domain.interfaces;

import br.ufrj.ic.erickgs.dcdt.readingconsumer.domain.dtos.Reading;

public interface ReadingPersistentStorageService {
    void store(Reading reading);
}
