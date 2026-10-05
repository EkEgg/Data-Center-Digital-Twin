package br.ufrj.ic.erickgs.dcdt.sensorpublisher.application.strategies;

import br.ufrj.ic.erickgs.dcdt.sensorpublisher.application.interfaces.ReadingValueGenerationStrategy;
import br.ufrj.ic.erickgs.dcdt.sensorpublisher.domain.dto.Reading;

import java.time.Duration;
import java.time.Instant;

public class SineSamplingStrategy implements ReadingValueGenerationStrategy {

    private final double timeMultiplier;
    private final double timeOffset;

    private final double sineMultiplier;
    private final double sineOffset;

    private static final Instant TIME_ORIGIN = Instant.ofEpochMilli(0);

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
        Instant time = Instant.now();
        long milliseconds = Duration.between(TIME_ORIGIN, time).toMillis();
        double value = sample(milliseconds);
        return new Reading(time, value);
    }
}
