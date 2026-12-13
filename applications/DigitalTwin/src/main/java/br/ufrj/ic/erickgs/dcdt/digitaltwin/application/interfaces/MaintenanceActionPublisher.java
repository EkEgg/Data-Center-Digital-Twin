package br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions.RefrigeratorConfigurationAction;

public interface MaintenanceActionPublisher {
    void publish(RefrigeratorConfigurationAction action);
}
