package br.ufrj.ic.erickgs.dcdt.readingpublisher.application.interfaces;

public interface SensorStateApplication {
    void offer(String measurement, String sensor, double sample);
}
