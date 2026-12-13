package br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site.Site;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site.Zone;

import java.time.Duration;
import java.time.Instant;

public interface SiteEvolutionModelService {

    Site evolveWithTime(Site site, Duration deltaTime);

    public double getCoolingByTemperatureAndTime(
            Zone zone,
            Site site,
            double targetTemperature,
            Instant targetTime
    );
}
