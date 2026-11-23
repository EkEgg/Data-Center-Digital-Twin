package br.ufrj.ic.erickgs.dcdt.actionconsumer.domain.interfaces;

import br.ufrj.ic.erickgs.dcdt.actionconsumer.domain.dtos.HumidityAdjustmentAction;
import br.ufrj.ic.erickgs.dcdt.actionconsumer.domain.dtos.TemperatureAdjustmentAction;

public interface MaintenanceActionVisitor<R> {
    R visit(TemperatureAdjustmentAction action);
    R visit(HumidityAdjustmentAction action);
}
