package br.ufrj.ic.erickgs.dcdt.physicaltwin.application.interfaces;

import br.ufrj.ic.erickgs.dcdt.physicaltwin.domain.dtos.Site;

public interface MetricsService {
    void emit(Site site);
}
