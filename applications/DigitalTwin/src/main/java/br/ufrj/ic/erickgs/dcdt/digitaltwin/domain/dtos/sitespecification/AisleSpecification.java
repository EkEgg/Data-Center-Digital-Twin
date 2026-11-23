package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.sitespecification;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.Actuator;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.Sensor;

import java.util.Collection;

public record AisleSpecification (
        Collection<RackSpecification> racks,
        Sensor temperatureSensor,
        Sensor humiditySensor,
        Actuator ventilator,
        Actuator humidifier,
        Actuator dehumidifier
) { }
