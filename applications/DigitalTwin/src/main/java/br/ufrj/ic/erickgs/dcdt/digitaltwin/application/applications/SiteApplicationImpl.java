package br.ufrj.ic.erickgs.dcdt.digitaltwin.application.applications;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces.SiteApplication;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.services.SiteDomainService;
import org.springframework.stereotype.Service;

@Service
public class SiteApplicationImpl implements SiteApplication {

    private final SiteDomainService siteDomainService;

    public SiteApplicationImpl(SiteDomainService siteDomainService) {
        this.siteDomainService = siteDomainService;
    }

    public void maintain() {
        siteDomainService.maintain();
    }
}
