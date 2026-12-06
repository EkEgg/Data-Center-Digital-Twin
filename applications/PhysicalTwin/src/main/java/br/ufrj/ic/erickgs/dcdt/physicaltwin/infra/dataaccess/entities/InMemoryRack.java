package br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.dataaccess.entities;

import java.util.Objects;

public class InMemoryRack {

    private final String id;
    private double power;
    private final double recyclingFactor;

    public InMemoryRack(String id, double power, double recyclingFactor) {
        this.id = id;
        this.power = power;
        this.recyclingFactor = recyclingFactor;
    }

    public String getId() {
        return id;
    }

    public double getPower() {
        return power;
    }

    public void setPower(double power) {
        this.power = power;
    }

    public double getRecyclingFactor() {
        return recyclingFactor;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        InMemoryRack that = (InMemoryRack) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
