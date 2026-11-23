package br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.entities;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.Reading;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.Sensor;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.SensorStateParameters;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.stream.DoubleStream;

public class SensorState {

    private final Sensor sensor;
    private final SensorStateParameters parameters;

    private Double sample = null;
    private Instant time = null;

    private Instant lastPublished = null;

    private final Collection<Double> samplesForValidation = new ArrayList<>();

    public SensorState(Sensor sensor, SensorStateParameters parameters) {
        this.sensor = sensor;
        this.parameters = parameters;
    }

    public Sensor sensor() {
        return this.sensor;
    }

    private boolean isInvalid() {
        return sample == null;
    }

    private double getValueFromValidationSamples() {

        DoubleStream sortedSamples = samplesForValidation
                .stream()
                .mapToDouble(Number::doubleValue)
                .sorted();

        int samplesCount = samplesForValidation.size();

        if (samplesCount % 2 == 1) {
            return sortedSamples
                    .skip(samplesCount / 2)
                    .findFirst()
                    .orElseThrow();
        } else {
            return sortedSamples
                    .skip(samplesCount / 2 - 1)
                    .limit(2)
                    .average()
                    .orElseThrow();
        }
    }

    public boolean offer(double sample) {

        Instant time = Instant.now();

        if (sample < parameters.minValueForAcceptance()) {
            return false;
        }
        if (sample > parameters.maxValueForAcceptance()) {
            return false;
        }

        if (isInvalid()) {

            samplesForValidation.add(sample);
            if (samplesForValidation.size() >= parameters.minSamplesForValidation()) {

                this.sample = getValueFromValidationSamples();
                this.time = time;

                samplesForValidation.clear();
            }

            return true;
        }

        double delta = Math.abs(this.sample - sample);
        if (delta > parameters.maxDeltaForAcceptance()) {
            return false;
        }

        this.sample = sample;
        this.time = time;

        return true;
    }

    public Reading getNewestReading() {

        if (isInvalid()) {
            return null;
        }

        if (parameters.keepReadingsNew()) {
            time = Instant.now();
        }

        if (lastPublished != null && lastPublished.compareTo(time) == 0) {
            return null;
        }

        return new Reading(sensor, time, sample);
    }

    public void setLastPublished(Instant time) {
        this.lastPublished = time;
    }
}
