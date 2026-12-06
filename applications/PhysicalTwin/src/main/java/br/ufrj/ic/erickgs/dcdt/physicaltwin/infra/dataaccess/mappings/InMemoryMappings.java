package br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.dataaccess.mappings;

import br.ufrj.ic.erickgs.dcdt.physicaltwin.domain.dtos.*;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.dataaccess.entities.*;

import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;

public class InMemoryMappings {

    public static Rack toRack(InMemoryRack rack) {
        return new Rack(rack.getId(), rack.getPower(), rack.getRecyclingFactor());
    }

    public static InMemoryRack toInMemoryRack(Rack rack) {
        return new InMemoryRack(rack.id(), rack.power(), rack.recyclingFactor());
    }

    public static Refrigerator toRefrigerator(InMemoryRefrigerator refrigerator) {
        return new Refrigerator(refrigerator.getId(), refrigerator.getPower());
    }

    public static InMemoryRefrigerator toInMemoryRefrigerator(Refrigerator refrigerator) {
        return new InMemoryRefrigerator(refrigerator.id(), refrigerator.power());
    }

    public static Zone toZone(InMemoryZone zone) {
        return new Zone(
                zone.getId(),
                zone.getTemperature(),
                zone.getHeatCapacity(),
                zone.getHeatTransferFactorWithOutside()
        );
    }

    public static InMemoryZone toInMemoryZone(Zone zone) {
        return new InMemoryZone(
                zone.id(),
                zone.temperature(),
                zone.heatCapacity(),
                zone.heatTransferFactorWithOutside()
        );
    }

    public static Site toSite(InMemorySite site) {

        Map<String, Zone> zones = site.getZones().stream()
                .map(InMemoryMappings::toZone)
                .collect(Collectors.toMap(Zone::id, z -> z));

        Map<String, Rack> racks = site.getRacks().stream()
                .map(InMemoryMappings::toRack)
                .collect(Collectors.toMap(Rack::id, r -> r));

        Map<String, Refrigerator> refrigerators = site.getRefrigerators().stream()
                .map(InMemoryMappings::toRefrigerator)
                .collect(Collectors.toMap(Refrigerator::id, r -> r));

        Collection<HeatTransfer<Rack>> rackHeatTransfers = site.getHeatTransfersWithRacks()
                .stream()
                .map(t -> new HeatTransfer<>(
                        racks.get(t.getSourceId()),
                        zones.get(t.getZoneId()),
                        t.getFactor()
                )).toList();

        Collection<HeatTransfer<Refrigerator>> refrigeratorHeatTransfers = site.getHeatTransfersWithRefrigerators()
                .stream()
                .map(t -> new HeatTransfer<>(
                        refrigerators.get(t.getSourceId()),
                        zones.get(t.getZoneId()),
                        t.getFactor()
                )).toList();

        Collection<HeatTransfer<Zone>> zoneHeatTransfers = site.getHeatTransfersWithZones()
                .stream()
                .map(t -> new HeatTransfer<>(
                        zones.get(t.getSourceId()),
                        zones.get(t.getZoneId()),
                        t.getFactor()
                )).toList();

        return new Site(
                site.getTime(),
                site.getOutsideTemperature(),
                zones.values(),
                racks.values(),
                refrigerators.values(),
                rackHeatTransfers,
                refrigeratorHeatTransfers,
                zoneHeatTransfers
        );
    }

    public static InMemorySite toInMemorySite(Site site) {
        return new InMemorySite(
                site.time(),
                site.outsideTemperature(),
                site.zones().stream().map(InMemoryMappings::toInMemoryZone).toList(),
                site.racks().stream().map(InMemoryMappings::toInMemoryRack).toList(),
                site.refrigerators().stream().map(InMemoryMappings::toInMemoryRefrigerator).toList(),
                site.heatTransfersFromRacks().stream()
                        .map(t -> new InMemoryHeatTransfer(
                                t.source().id(),
                                t.zone().id(),
                                t.factor())
                        ).toList(),
                site.heatTransfersFromRefrigerators().stream()
                        .map(t -> new InMemoryHeatTransfer(
                                t.source().id(),
                                t.zone().id(),
                                t.factor())
                        ).toList(),
                site.heatTransfersFromZones().stream()
                        .map(t -> new InMemoryHeatTransfer(
                                t.source().id(),
                                t.zone().id(),
                                t.factor())
                        ).toList()
        );
    }
}
