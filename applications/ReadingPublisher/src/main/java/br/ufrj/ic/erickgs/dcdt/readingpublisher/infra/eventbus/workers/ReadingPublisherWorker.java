package br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.eventbus.workers;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.application.interfaces.ReadingApplication;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ReadingPublisherWorker {

    private final ReadingApplication readingApplication;

    public ReadingPublisherWorker(ReadingApplication readingApplication) {
        this.readingApplication = readingApplication;
    }

    @Scheduled(fixedRateString = "${reading-publisher-worker.rate}")
    public void run() {
        readingApplication.publish();
    }
}
