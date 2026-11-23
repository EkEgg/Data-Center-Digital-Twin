package br.ufrj.ic.erickgs.dcdt.actionconsumer.domain.dtos;

import br.ufrj.ic.erickgs.dcdt.actionconsumer.domain.interfaces.MaintenanceAction;
import br.ufrj.ic.erickgs.dcdt.actionconsumer.domain.interfaces.MaintenanceActionVisitor;

public record TemperatureAdjustmentAction(
        String actuatorName,
        double difference
) implements MaintenanceAction {

    @Override
    public <R> R accept(MaintenanceActionVisitor<R> visitor) {
        return visitor.visit(this);
    }

}
