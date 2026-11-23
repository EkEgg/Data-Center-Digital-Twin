package br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.dtos.Reading;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.Sensor;

import java.util.Collection;

public interface ReadingRepository {
    Collection<Reading> getLatestTemperatureReadings(Collection<Sensor> sensors);
    Collection<Reading> getLatestHumidityReadings(Collection<Sensor> sensors);
}
