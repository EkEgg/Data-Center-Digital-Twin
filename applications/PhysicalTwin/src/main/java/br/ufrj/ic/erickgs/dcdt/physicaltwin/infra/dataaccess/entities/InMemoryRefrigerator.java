package br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.dataaccess.entities;

import java.util.Objects;

public class InMemoryRefrigerator {

    private final String id;
    private double power;

    public InMemoryRefrigerator(String id, double power) {
        this.id = id;
        this.power = power;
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

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        InMemoryRefrigerator that = (InMemoryRefrigerator) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
