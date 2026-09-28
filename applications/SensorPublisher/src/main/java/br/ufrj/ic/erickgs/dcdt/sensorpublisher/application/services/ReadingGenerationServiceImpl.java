package br.ufrj.ic.erickgs.dcdt.sensorpublisher.application.services;

import br.ufrj.ic.erickgs.dcdt.sensorpublisher.application.interfaces.ReadingValueGenerationStrategy;
import br.ufrj.ic.erickgs.dcdt.sensorpublisher.domain.dto.Reading;
import br.ufrj.ic.erickgs.dcdt.sensorpublisher.domain.interfaces.ReadingGenerationService;

public class ReadingGenerationServiceImpl implements ReadingGenerationService {

    private final ReadingValueGenerationStrategy readingValueGenerationStrategy;

    public ReadingGenerationServiceImpl(ReadingValueGenerationStrategy readingValueGenerationStrategy) {
        this.readingValueGenerationStrategy = readingValueGenerationStrategy;
    }

    @Override
    public Reading generate() {
        return readingValueGenerationStrategy.generate();
    }
}
