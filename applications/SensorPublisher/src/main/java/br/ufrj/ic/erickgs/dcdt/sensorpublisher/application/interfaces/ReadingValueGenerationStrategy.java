package br.ufrj.ic.erickgs.dcdt.sensorpublisher.application.interfaces;

import br.ufrj.ic.erickgs.dcdt.sensorpublisher.domain.dto.Reading;

public interface ReadingValueGenerationStrategy {
    
    Reading generate();
    
}
