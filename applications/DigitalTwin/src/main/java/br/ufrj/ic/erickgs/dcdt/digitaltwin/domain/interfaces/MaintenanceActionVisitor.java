package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions.DehumidifierConfigurationAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions.HumidifierConfigurationAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions.VentilatorConfigurationAction;

public interface MaintenanceActionVisitor<R> {
    R visit(VentilatorConfigurationAction action);
    R visit(HumidifierConfigurationAction action);
    R visit(DehumidifierConfigurationAction action);
}
