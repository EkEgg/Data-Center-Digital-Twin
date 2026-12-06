package br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.dataaccess.entities;

import java.util.Objects;

public class InMemoryZone {

    private final String id;

    private double temperature;

    private final double heatCapacity;
    private final double heatTransferFactorWithOutside;

    public InMemoryZone(
            String id,
            double temperature,
            double heatCapacity,
            double heatTransferFactorWithOutside
    ) {
        this.id = id;
        this.temperature = temperature;
        this.heatCapacity = heatCapacity;
        this.heatTransferFactorWithOutside = heatTransferFactorWithOutside;
    }

    public String getId() {
        return id;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public double getHeatCapacity() {
        return heatCapacity;
    }

    public double getHeatTransferFactorWithOutside() {
        return heatTransferFactorWithOutside;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        InMemoryZone that = (InMemoryZone) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

}
