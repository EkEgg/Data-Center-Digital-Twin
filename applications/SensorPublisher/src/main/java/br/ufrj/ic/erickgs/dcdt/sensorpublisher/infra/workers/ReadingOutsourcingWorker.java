package br.ufrj.ic.erickgs.dcdt.sensorpublisher.infra.workers;

import br.ufrj.ic.erickgs.dcdt.sensorpublisher.application.applications.ReadingApplication;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ReadingOutsourcingWorker {

    private final ReadingApplication readingApplication;

    public ReadingOutsourcingWorker(ReadingApplication readingApplication) {
        this.readingApplication = readingApplication;
    }

    @Scheduled(fixedRateString = "${reading-outsourcing-worker.rate}")
    public void run() {
        readingApplication.outsource();
    }
}
