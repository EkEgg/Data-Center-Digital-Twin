package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.sitespecification;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.Sensor;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site.Refrigerator;

import java.util.Collection;

public record SiteSpecification(

        Sensor outsideTemperatureSensor,

        Collection<ZoneSpecification> zones,
        Collection<RackSpecification> racks,
        Collection<RefrigeratorSpecification> refrigerators,

        Collection<RackHeatTransferSpecification> heatTransfersFromRacks,
        Collection<RefrigeratorHeatTransferSpecification> heatTransfersFromRefrigerators,
        Collection<ZoneHeatTransferSpecification> heatTransfersFromZones

) { }