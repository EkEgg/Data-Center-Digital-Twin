package br.ufrj.ic.erickgs.dcdt.actionconsumer.domain.interfaces;

public interface MaintenanceAction {
    <R> R accept(MaintenanceActionVisitor<R> visitor);
}
