package br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.interfaces;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.Reading;

public interface SensorStateService {
    void offer(String measurement, String sensor, double sample);
    Reading get(String measurement, String sensor);
}
