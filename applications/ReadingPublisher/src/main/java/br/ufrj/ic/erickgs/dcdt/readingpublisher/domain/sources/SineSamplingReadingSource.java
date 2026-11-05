package br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.sources;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.Reading;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.interfaces.ReadingSource;

import java.time.Instant;

public class SineSamplingReadingSource implements ReadingSource {

    private final String measurement;
    private final String sensor;

    private final double timeMultiplier;
    private final double timeOffset;

    private final double sineMultiplier;
    private final double sineOffset;

    public SineSamplingReadingSource(
            String measurement,
            String sensor,
            double timeMultiplier,
            double timeOffset,
            double sineMultiplier,
            double sineOffset
    ) {
        this.measurement = measurement;
        this.sensor = sensor;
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
    public Reading generateReading() {
        Instant time = Instant.now();
        long milliseconds = time.toEpochMilli();
        double value = sample(milliseconds);
        return new Reading(measurement, sensor, time, value);
    }
}
