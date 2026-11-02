package br.ufrj.ic.erickgs.dcdt.readingpublisher.application.services;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.application.interfaces.ReadingPublisher;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.Reading;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.interfaces.ReadingPublicationService;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.interfaces.ReadingSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.task.AsyncTaskExecutor;
import org.springframework.core.task.SimpleAsyncTaskExecutor;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

@Service
public class ReadingPublicationServiceImpl implements ReadingPublicationService {

    private final ReadingPublisher readingPublisher;
    private final AsyncTaskExecutor taskExecutor;

    private final Logger logger = LoggerFactory.getLogger(ReadingPublicationServiceImpl.class);

    public ReadingPublicationServiceImpl(ReadingPublisher readingPublisher) {

        this.readingPublisher = readingPublisher;

        SimpleAsyncTaskExecutor threadPoolExecutor = new SimpleAsyncTaskExecutor();
        threadPoolExecutor.setVirtualThreads(true);
        this.taskExecutor = threadPoolExecutor;
    }

    private void publishFromSource(ReadingSource readingSource) {

        Reading reading = readingSource.generateReading();
        if (reading == null) {
            return;
        }

        readingPublisher.publish(reading);

        logger.info(
                "Published reading. Measurement: {}. Origin: {}. Time: {}.",
                reading.measurement(),
                reading.origin(),
                reading.time()
        );
    }

    @Override
    public void publishFromSources(Collection<ReadingSource> readingSources) {

        Collection<CompletableFuture<?>> futures = new ArrayList<>();

        for (ReadingSource readingSource : readingSources) {
            CompletableFuture<?> future = taskExecutor.submitCompletable(
                    () -> publishFromSource(readingSource)
            );
            futures.add(future);
        }

        CompletableFuture<?>[] futuresArray = futures.toArray(CompletableFuture[]::new);
        CompletableFuture.allOf(futuresArray).join();
    }
}
