package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.services;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.entities.site.Site;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.MaintenanceAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.MaintenanceService;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.SiteStateRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class SiteDomainService {

    private final SiteStateRepository siteStateRepository;
    private final MaintenanceService maintenanceService;

    public SiteDomainService(
            SiteStateRepository siteStateRepository,
            MaintenanceService maintenanceService
    ) {
        this.siteStateRepository = siteStateRepository;
        this.maintenanceService = maintenanceService;
    }

    public void maintain() {
        Site site = siteStateRepository.getLatestSiteState();
        Collection<MaintenanceAction> actions = site.getNecessaryActions();
        maintenanceService.execute(actions);
    }
}
