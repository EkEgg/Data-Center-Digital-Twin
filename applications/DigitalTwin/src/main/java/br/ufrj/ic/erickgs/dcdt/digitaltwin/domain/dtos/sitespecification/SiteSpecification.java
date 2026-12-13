package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.sitespecification;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.Sensor;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site.Refrigerator;

import java.util.Collection;

public record SiteSpecification(
        Sensor outsideTemperatureSensor,
        Collection<ZoneSpecification> zones
) { }