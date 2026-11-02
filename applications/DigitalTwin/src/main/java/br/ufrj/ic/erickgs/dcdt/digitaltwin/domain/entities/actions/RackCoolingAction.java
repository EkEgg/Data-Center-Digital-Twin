package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.entities.actions;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.MaintenanceAction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RackCoolingAction implements MaintenanceAction {

    private final int rackIndex;

    private final Logger logger = LoggerFactory.getLogger(RackCoolingAction.class);

    public RackCoolingAction(int rackIndex) {
        this.rackIndex = rackIndex;
    }

    @Override
    public void take() {
        logger.info("Rack {} needs cooling.", rackIndex);
    }
}
