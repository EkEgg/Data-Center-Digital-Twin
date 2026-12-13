package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions.RefrigeratorConfigurationAction;

public interface MaintenanceActionVisitor<R> {
    R visit(RefrigeratorConfigurationAction action);
}
