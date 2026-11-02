package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces;

import java.util.Collection;

public interface MaintenanceService {
    void execute(Collection<MaintenanceAction> actions);
}
