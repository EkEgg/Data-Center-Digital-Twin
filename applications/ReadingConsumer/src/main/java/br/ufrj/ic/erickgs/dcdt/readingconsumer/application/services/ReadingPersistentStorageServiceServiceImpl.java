package br.ufrj.ic.erickgs.dcdt.readingconsumer.application.services;

import br.ufrj.ic.erickgs.dcdt.readingconsumer.application.interfaces.ReadingRepository;
import br.ufrj.ic.erickgs.dcdt.readingconsumer.domain.dtos.Reading;
import br.ufrj.ic.erickgs.dcdt.readingconsumer.domain.interfaces.ReadingPersistentStorageService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ReadingPersistentStorageServiceServiceImpl implements ReadingPersistentStorageService {

    private final ReadingRepository readingRepository;
    private final Logger logger = LoggerFactory.getLogger(ReadingPersistentStorageServiceServiceImpl.class);

    public ReadingPersistentStorageServiceServiceImpl(ReadingRepository readingRepository) {
        this.readingRepository = readingRepository;
    }

    @Override
    public void store(Reading reading) {

        logger.info(
                "Storing reading. Measurement: {}. Origin: {}. Time: {}.",
                reading.measurement().id(),
                reading.origin().id(),
                reading.time()
        );

        readingRepository.write(reading);
    }
}
