package br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.eventbus.workers;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces.SiteApplication;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class SiteMaintenanceWorker {

    private final SiteApplication siteApplication;

    public SiteMaintenanceWorker(SiteApplication siteApplication) {
        this.siteApplication = siteApplication;
    }

    @Scheduled(fixedRateString = "${site-maintenance-worker.rate}")
    public void run() {
        siteApplication.maintain();
    }
}
