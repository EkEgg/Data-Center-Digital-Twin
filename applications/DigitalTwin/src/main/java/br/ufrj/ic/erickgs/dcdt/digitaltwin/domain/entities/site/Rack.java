package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.entities.site;

public class Rack {

    private final double temperature;

    public Rack(double temperature) {
        this.temperature = temperature;
    }

    public double temperature() {
        return temperature;
    }
}
