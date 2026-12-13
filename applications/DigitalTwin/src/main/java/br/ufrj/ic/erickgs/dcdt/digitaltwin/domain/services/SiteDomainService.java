package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.services;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site.Site;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.MaintenanceAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.MaintenanceActionVisitor;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.SiteMaintenanceService;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.SiteStateService;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class SiteDomainService {

    private final SiteStateService siteStateService;
    private final MaintenanceActionVisitor<Void> executingMaintenanceActionVisitor;
    private final SiteMaintenanceService siteMaintenanceService;

    public SiteDomainService(
            SiteStateService siteStateService,
            MaintenanceActionVisitor<Void> executingMaintenanceActionVisitor,
            SiteMaintenanceService siteMaintenanceService
    ) {
        this.siteStateService = siteStateService;
        this.executingMaintenanceActionVisitor = executingMaintenanceActionVisitor;
        this.siteMaintenanceService = siteMaintenanceService;
    }

    public void maintain() {
        Site site = siteStateService.getCurrentState();
        Collection<MaintenanceAction> actions = siteMaintenanceService.getMaintenanceActions(site);
        actions.forEach(action -> action.accept(executingMaintenanceActionVisitor));
    }
}
