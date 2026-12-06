package br.ufrj.ic.erickgs.dcdt.physicaltwin.application.interfaces;

import br.ufrj.ic.erickgs.dcdt.physicaltwin.domain.dtos.Site;

import java.time.Duration;

public interface SiteTimeEvolutionService {
    Site evolve(Site site, Duration deltaTime);
}
