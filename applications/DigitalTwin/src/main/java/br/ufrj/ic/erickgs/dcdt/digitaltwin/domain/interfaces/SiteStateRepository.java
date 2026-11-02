package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.entities.site.Site;

public interface SiteStateRepository {
    Site getLatestSiteState();
}
