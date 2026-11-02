package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.entities.actions;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.MaintenanceAction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RackHeatingAction implements MaintenanceAction {

    private final int rackIndex;

    private final Logger logger = LoggerFactory.getLogger(RackHeatingAction.class);

    public RackHeatingAction(int rackIndex) {
        this.rackIndex = rackIndex;
    }

    @Override
    public void take() {
        logger.info("Rack {} needs heating.", rackIndex);
    }
}
