package br.ufrj.ic.erickgs.dcdt.actionconsumer.application.interfaces;

import br.ufrj.ic.erickgs.dcdt.actionconsumer.domain.dtos.Actuator;
import br.ufrj.ic.erickgs.dcdt.actionconsumer.domain.dtos.actions.RefrigeratorConfigurationAction;

public interface ActionsApplication {
    void execute(RefrigeratorConfigurationAction action);
}
