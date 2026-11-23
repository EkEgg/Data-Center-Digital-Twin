package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.Actuator;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.MaintenanceAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.MaintenanceActionVisitor;

public record VentilatorConfigurationAction(
        Actuator actuator,
        double airSupplyDelta
) implements MaintenanceAction {
    @Override
    public <R> R accept(MaintenanceActionVisitor<R> visitor) {
        return visitor.visit(this);
    }
}
