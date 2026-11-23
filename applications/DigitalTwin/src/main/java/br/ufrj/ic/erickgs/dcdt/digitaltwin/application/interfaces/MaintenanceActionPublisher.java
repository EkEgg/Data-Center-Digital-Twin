package br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions.DehumidifierConfigurationAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions.HumidifierConfigurationAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions.VentilatorConfigurationAction;

public interface MaintenanceActionPublisher {
    void publish(VentilatorConfigurationAction action);
    void publish(HumidifierConfigurationAction action);
    void publish(DehumidifierConfigurationAction action);
}
