package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces;

public interface MaintenanceAction {
    <R> R accept(MaintenanceActionVisitor<R> visitor);
}
