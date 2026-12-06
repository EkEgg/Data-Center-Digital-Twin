package br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.dataaccess.entities;

import java.time.Instant;
import java.util.Collection;

public class InMemorySite {

    private Instant time;

    private double outsideTemperature;

    private final Collection<InMemoryZone> zones;
    private final Collection<InMemoryRack> racks;
    private final Collection<InMemoryRefrigerator> refrigerators;

    private final Collection<InMemoryHeatTransfer> heatTransfersWithRacks;
    private final Collection<InMemoryHeatTransfer> heatTransfersWithRefrigerators;
    private final Collection<InMemoryHeatTransfer> heatTransfersWithZones;

    public InMemorySite(
            Instant time,
            double outsideTemperature,
            Collection<InMemoryZone> zones,
            Collection<InMemoryRack> racks,
            Collection<InMemoryRefrigerator> refrigerators,
            Collection<InMemoryHeatTransfer> heatTransfersWithRacks,
            Collection<InMemoryHeatTransfer> heatTransfersWithRefrigerators,
            Collection<InMemoryHeatTransfer> heatTransfersWithZones
    ) {
        this.time = time;
        this.outsideTemperature = outsideTemperature;
        this.zones = zones;
        this.racks = racks;
        this.refrigerators = refrigerators;
        this.heatTransfersWithRacks = heatTransfersWithRacks;
        this.heatTransfersWithRefrigerators = heatTransfersWithRefrigerators;
        this.heatTransfersWithZones = heatTransfersWithZones;
    }

    public double getOutsideTemperature() {
        return outsideTemperature;
    }

    public void setOutsideTemperature(double outsideTemperature) {
        this.outsideTemperature = outsideTemperature;
    }

    public Collection<InMemoryZone> getZones() {
        return zones;
    }

    public Collection<InMemoryRack> getRacks() {
        return racks;
    }

    public Collection<InMemoryRefrigerator> getRefrigerators() {
        return refrigerators;
    }

    public Instant getTime() {
        return time;
    }

    public Collection<InMemoryHeatTransfer> getHeatTransfersWithRacks() {
        return heatTransfersWithRacks;
    }

    public Collection<InMemoryHeatTransfer> getHeatTransfersWithRefrigerators() {
        return heatTransfersWithRefrigerators;
    }

    public Collection<InMemoryHeatTransfer> getHeatTransfersWithZones() {
        return heatTransfersWithZones;
    }

    public void setTime(Instant time) {
        this.time = time;
    }
}
