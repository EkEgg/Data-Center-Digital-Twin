package br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site.Site;

import java.time.Duration;

public interface SiteTimeEvolutionService {
    Site evolve(Site site, Duration deltaTime);
}
