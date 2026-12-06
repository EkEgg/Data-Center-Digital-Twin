package br.ufrj.ic.erickgs.dcdt.physicaltwin.domain.interfaces;

import br.ufrj.ic.erickgs.dcdt.physicaltwin.domain.dtos.Site;

public interface SiteRepository {

    void setOutsideTemperature(double temperature);

    Site getLatest();

    void update(Site site);
}
