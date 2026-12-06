package br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.dataaccess.entities;

public class InMemoryHeatTransfer {

    private final String sourceId;
    private final String zoneId;
    private final double factor;

    public InMemoryHeatTransfer(String sourceId, String zoneId, double factor) {
        this.sourceId = sourceId;
        this.zoneId = zoneId;
        this.factor = factor;
    }

    public String getSourceId() {
        return sourceId;
    }

    public String getZoneId() {
        return zoneId;
    }

    public double getFactor() {
        return factor;
    }
}
