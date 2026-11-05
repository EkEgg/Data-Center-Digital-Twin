package br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.initialization.dtos;

public class SineSamplingReadingSourceDto extends ReadingSourceDto {

    private final String measurement;
    private final String sensor;
    private final double timeMultiplier;
    private final double timeOffset;
    private final double sineMultiplier;
    private final double sineOffset;

    public SineSamplingReadingSourceDto(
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

    public String measurement() {
        return measurement;
    }

    public String sensor() {
        return sensor;
    }

    public double timeMultiplier() {
        return timeMultiplier;
    }

    public double timeOffset() {
        return timeOffset;
    }

    public double sineMultiplier() {
        return sineMultiplier;
    }

    public double sineOffset() {
        return sineOffset;
    }
}
