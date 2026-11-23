package br.ufrj.ic.erickgs.dcdt.readingpublisher.application.services;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.application.dtos.LockedSensorState;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.application.interfaces.ReadingPublisher;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.application.interfaces.SensorStateService;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.Reading;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.Sensor;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.entities.SensorState;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.interfaces.ReadingPublicationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.task.AsyncTaskExecutor;
import org.springframework.core.task.SimpleAsyncTaskExecutor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

@Service
public class ReadingPublicationServiceImpl implements ReadingPublicationService {

    private final SensorStateService sensorStateService;

    private final ReadingPublisher readingPublisher;
    private final AsyncTaskExecutor taskExecutor;

    private final Logger logger = LoggerFactory.getLogger(ReadingPublicationServiceImpl.class);

    public ReadingPublicationServiceImpl(
            SensorStateService sensorStateService,
            ReadingPublisher readingPublisher
    ) {

        this.sensorStateService = sensorStateService;
        this.readingPublisher = readingPublisher;

        SimpleAsyncTaskExecutor threadPoolExecutor = new SimpleAsyncTaskExecutor();
        threadPoolExecutor.setVirtualThreads(true);
        this.taskExecutor = threadPoolExecutor;
    }

    private void publish(Sensor sensor) {

        Reading reading;
        try (LockedSensorState lockedState = sensorStateService.getLockedSensorState(sensor)) {

            SensorState sensorState = lockedState.sensorState();

            reading = sensorState.getNewestReading();
            if (reading == null) {
                return;
            }

            sensorState.setLastPublished(reading.time());
        }

        readingPublisher.publish(reading);

        logger.info(
                "Published reading. Sensor: {}:{}. Time: {}.",
                reading.sensor().measurement(),
                reading.sensor().name(),
                reading.time()
        );
    }

    @Override
    public void publish(Collection<Sensor> sensors) {

        Collection<CompletableFuture<?>> futures = new ArrayList<>();

        for (Sensor sensor : sensors) {
            CompletableFuture<?> future = taskExecutor.submitCompletable(
                    () -> publish(sensor)
            );
            futures.add(future);
        }

        CompletableFuture<?>[] futuresArray = futures.toArray(CompletableFuture[]::new);
        CompletableFuture.allOf(futuresArray).join();
    }
}
