package br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.eventbus.workers;

import br.ufrj.ic.erickgs.dcdt.physicaltwin.domain.interfaces.MetricsApplication;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class MetricsEmissionWorker {

    private final MetricsApplication metricsApplication;

    public MetricsEmissionWorker(MetricsApplication metricsApplication) {
        this.metricsApplication = metricsApplication;
    }

    @Scheduled(fixedRateString = "${metrics-emission-worker.rate}")
    public void run() {
        metricsApplication.emitCurrent();
    }
}
