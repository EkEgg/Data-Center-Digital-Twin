package br.ufrj.ic.erickgs.dcdt.actionconsumer.domain.dtos;

import br.ufrj.ic.erickgs.dcdt.actionconsumer.domain.enums.ActuatorType;

public record Actuator (
        ActuatorType type,
        String name
) { }
