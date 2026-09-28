package br.ufrj.ic.erickgs.dcdt.sensorpublisher.application.strategies;

import br.ufrj.ic.erickgs.dcdt.sensorpublisher.application.interfaces.ReadingValueGenerationStrategy;
import br.ufrj.ic.erickgs.dcdt.sensorpublisher.domain.dto.Reading;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;

public class SineSamplingStrategy implements ReadingValueGenerationStrategy {

    private final double timeMultiplier;
    private final double timeOffset;

    private final double sineMultiplier;
    private final double sineOffset;

    private static final LocalDateTime TIME_ORIGIN = LocalDateTime.of(
            2000, 1, 1,
            0, 0, 0, 0
    );

    public SineSamplingStrategy(
            double timeMultiplier,
            double timeOffset,
            double sineMultiplier,
            double sineOffset
    ) {
        this.timeMultiplier = timeMultiplier;
        this.timeOffset = timeOffset;
        this.sineMultiplier = sineMultiplier;
        this.sineOffset = sineOffset;
    }

    private double sample(long time) {
        double t = (timeMultiplier * time) + timeOffset;
        double sine = Math.sin(t);
        return (sineMultiplier * sine) + sineOffset;
    }

    @Override
    public Reading generate() {

        ZonedDateTime time = ZonedDateTime.now();
        LocalDateTime localTime = time.toLocalDateTime();

        long milliseconds = Duration.between(TIME_ORIGIN, localTime).toMillis();
        double value = sample(milliseconds);

        return new Reading(time, value);
    }
}
