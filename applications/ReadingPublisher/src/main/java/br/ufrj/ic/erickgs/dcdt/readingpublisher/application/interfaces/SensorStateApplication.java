package br.ufrj.ic.erickgs.dcdt.readingpublisher.application.interfaces;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.Sensor;

public interface SensorStateApplication {
    void offerSample(Sensor sensor, double sample);
}
