package br.ufrj.ic.erickgs.dcdt.actionconsumer.domain.dtos.actions;

import br.ufrj.ic.erickgs.dcdt.actionconsumer.domain.dtos.Actuator;

public record RefrigeratorConfigurationAction(
        Actuator actuator,
        double power
) { }
