package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.services;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site.Site;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.MaintenanceAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.MaintenanceActionVisitor;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.SiteStateService;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class SiteDomainService {

    private final SiteStateService siteStateService;
    private final MaintenanceActionVisitor<Void> executingMaintenanceActionVisitor;

    public SiteDomainService(
            SiteStateService siteStateService,
            MaintenanceActionVisitor<Void> executingMaintenanceActionVisitor
    ) {
        this.siteStateService = siteStateService;
        this.executingMaintenanceActionVisitor = executingMaintenanceActionVisitor;
    }

    public void maintain() {
        Site site = siteStateService.getCurrentState();
        Collection<MaintenanceAction> actions = site.getMaintenanceActions();
        actions.forEach(action -> action.accept(executingMaintenanceActionVisitor));
    }
}
