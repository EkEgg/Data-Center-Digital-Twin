package br.ufrj.ic.erickgs.dcdt.readingconsumer.domain.services;

import br.ufrj.ic.erickgs.dcdt.readingconsumer.domain.dtos.Reading;
import br.ufrj.ic.erickgs.dcdt.readingconsumer.domain.interfaces.ReadingPersistentStorageService;
import org.springframework.stereotype.Service;

@Service
public class ReadingDomainService {

    private final ReadingPersistentStorageService readingPersistentStorageService;

    public ReadingDomainService(ReadingPersistentStorageService readingPersistentStorageService) {
        this.readingPersistentStorageService = readingPersistentStorageService;
    }

    public void store(Reading reading) {
        readingPersistentStorageService.store(reading);
    }
}
