package br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.initialization.dtos;

public class SensorStateReadingSourceDto extends ReadingSourceDto {

    private final String measurement;
    private final String sensor;

    public SensorStateReadingSourceDto(String measurement, String sensor) {
        this.measurement = measurement;
        this.sensor = sensor;
    }

    public String measurement() {
        return measurement;
    }

    public String sensor() {
        return sensor;
    }
}
