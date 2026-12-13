package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site;

import java.time.Instant;
import java.util.Collection;

public record Site(

        Instant time,
        double outsideTemperature,

        Collection<Zone> zones,
        Collection<Rack> racks,
        Collection<Refrigerator> refrigerators,

        Collection<HeatTransfer<Rack>> heatTransfersFromRacks,
        Collection<HeatTransfer<Refrigerator>> heatTransfersFromRefrigerators,
        Collection<HeatTransfer<Zone>> heatTransfersFromZones

) { }