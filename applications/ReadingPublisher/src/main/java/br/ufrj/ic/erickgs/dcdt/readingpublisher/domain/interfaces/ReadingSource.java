package br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.interfaces;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.Reading;

public interface ReadingSource {
    Reading generateReading();
}
