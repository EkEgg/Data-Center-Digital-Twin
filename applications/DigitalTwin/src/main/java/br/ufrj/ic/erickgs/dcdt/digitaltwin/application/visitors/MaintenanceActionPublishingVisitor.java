package br.ufrj.ic.erickgs.dcdt.digitaltwin.application.visitors;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces.MaintenanceActionPublisher;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions.DehumidifierConfigurationAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions.HumidifierConfigurationAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions.VentilatorConfigurationAction;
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
    public Void visit(VentilatorConfigurationAction action) {
        logger.info(
                "Issuing ventilator config action. Actuator: {}. Air supply delta: {}.",
                action.actuator(),
                action.airSupplyDelta()
        );
        maintenanceActionPublisher.publish(action);
        return null;
    }

    @Override
    public Void visit(HumidifierConfigurationAction action) {
        logger.info(
                "Issuing humidifier config action. Actuator: {}. Enable: {}.",
                action.actuator(),
                action.enable()
        );
        maintenanceActionPublisher.publish(action);
        return null;
    }

    @Override
    public Void visit(DehumidifierConfigurationAction action) {
        logger.info(
                "Issuing dehumidifier config action. Actuator: {}. Enable: {}.",
                action.actuator(),
                action.enable()
        );
        maintenanceActionPublisher.publish(action);
        return null;
    }
}
