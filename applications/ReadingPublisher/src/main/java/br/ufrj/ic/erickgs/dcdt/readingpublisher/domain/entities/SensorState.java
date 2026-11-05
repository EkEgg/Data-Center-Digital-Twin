package br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.entities;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.Reading;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Optional;
import java.util.stream.DoubleStream;

public class SensorState {

    private final String sensor;
    private final String measurement;

    private Double sample = null;
    private Instant lastOffered = null;

    private final double minValueForAcceptance;
    private final double maxValueForAcceptance;

    private final double minDifferenceForAcceptance;
    private final double maxDifferenceForAcceptance;

    private final int minSamplesForValidation;
    private final Collection<Double> samplesForValidation = new ArrayList<>();;

    public SensorState(
            String sensor,
            String measurement,
            Double minValueForAcceptance,
            Double maxValueForAcceptance,
            Double minDifferenceForAcceptance,
            Double maxDifferenceForAcceptance,
            Integer minSamplesForValidation
    ) {
        this.sensor = sensor;
        this.measurement = measurement;

        this.minValueForAcceptance = Optional.ofNullable(minValueForAcceptance).orElse(Double.MIN_VALUE);
        this.maxValueForAcceptance = Optional.ofNullable(maxValueForAcceptance).orElse(Double.MAX_VALUE);
        if (this.minValueForAcceptance > this.maxValueForAcceptance) {
            throw new IllegalArgumentException(
                    "minValueForAcceptance must not be greater than maxValueForAcceptance."
            );
        }

        this.minDifferenceForAcceptance = Optional.ofNullable(minDifferenceForAcceptance).orElse(0.0);
        this.maxDifferenceForAcceptance = Optional.ofNullable(maxDifferenceForAcceptance).orElse(Double.MAX_VALUE);
        if (this.minDifferenceForAcceptance < 0) {
            throw new IllegalArgumentException(
                    "minDifferenceForAcceptance must not be negative."
            );
        }
        if (this.minDifferenceForAcceptance > this.maxDifferenceForAcceptance) {
            throw new IllegalArgumentException(
                    "minDifferenceForAcceptance must not be greater than maxDifferenceForAcceptance."
            );
        }

        this.minSamplesForValidation = Optional.ofNullable(minSamplesForValidation).orElse(1);
        if (this.minSamplesForValidation < 1) {
            throw new IllegalArgumentException(
                    "minSamplesForValidation must be 1 or greater."
            );
        }
    }

    private boolean isInvalid() {
        return sample == null;
    }

    private void validate() {

        DoubleStream sortedSamples = samplesForValidation
                .stream()
                .mapToDouble(Number::doubleValue)
                .sorted();

        int samplesCount = samplesForValidation.size();

        if (samplesCount % 2 == 1) {
            sample = sortedSamples
                    .skip(samplesCount / 2)
                    .findFirst()
                    .orElseThrow();
        } else {
            sample = sortedSamples
                    .skip(samplesCount / 2 - 1)
                    .limit(2)
                    .average()
                    .orElseThrow();
        }

        samplesForValidation.clear();
    }

    private void addForValidation(double sample) {
        samplesForValidation.add(sample);
        if (samplesForValidation.size() >= minSamplesForValidation) {
            validate();
        }
    }

    public void offer(double sample) {

        lastOffered = Instant.now();

        if (sample < minValueForAcceptance) {
            return;
        }
        if (sample > maxValueForAcceptance) {
            return;
        }

        if (isInvalid()) {
            addForValidation(sample);
            return;
        }

        double difference = Math.abs(this.sample - sample);

        if (difference < minDifferenceForAcceptance) {
            return;
        }
        if (difference > maxDifferenceForAcceptance) {
            return;
        }

        this.sample = sample;
    }

    public String sensor() {
        return sensor;
    }

    public String measurement() {
        return measurement;
    }

    public double sample() {
        return sample;
    }

    public Instant lastOffered() {
        return lastOffered;
    }

    public Reading reading() {

        if (isInvalid()) {
            return null;
        }

        return new Reading(
                measurement,
                sensor,
                lastOffered,
                sample
        );
    }
}
