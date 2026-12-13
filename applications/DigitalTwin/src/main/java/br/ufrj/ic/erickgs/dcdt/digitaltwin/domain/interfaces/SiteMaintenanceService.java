package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site.Site;

import java.util.Collection;

public interface SiteMaintenanceService {
    Collection<MaintenanceAction> getMaintenanceActions(Site site);
}
