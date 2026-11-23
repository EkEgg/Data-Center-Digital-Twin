package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.Actuator;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.MaintenanceAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.MaintenanceActionVisitor;

public record DehumidifierConfigurationAction (
        Actuator actuator,
        boolean enable
)  implements MaintenanceAction  {
    @Override
    public <R> R accept(MaintenanceActionVisitor<R> visitor) {
        return visitor.visit(this);
    }
}
