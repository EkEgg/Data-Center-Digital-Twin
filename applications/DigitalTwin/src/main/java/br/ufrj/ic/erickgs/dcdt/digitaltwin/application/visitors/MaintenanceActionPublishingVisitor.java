package br.ufrj.ic.erickgs.dcdt.digitaltwin.application.visitors;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces.MaintenanceActionPublisher;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions.RefrigeratorConfigurationAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.MaintenanceActionVisitor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class MaintenanceActionPublishingVisitor implements MaintenanceActionVisitor<Void> {

    private final MaintenanceActionPublisher maintenanceActionPublisher;
    private final Logger logger = LoggerFactory.getLogger(MaintenanceActionPublishingVisitor.class);

    public MaintenanceActionPublishingVisitor(MaintenanceActionPublisher maintenanceActionPublisher) {
        this.maintenanceActionPublisher = maintenanceActionPublisher;
    }

    @Override
    public Void visit(RefrigeratorConfigurationAction action) {
        logger.info(
                "Issuing refrigerator config action. Actuator: {}. Power: {}.",
                action.actuator(),
                action.power()
        );
        maintenanceActionPublisher.publish(action);
        return null;
    }
}
