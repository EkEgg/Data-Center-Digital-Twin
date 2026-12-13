package br.ufrj.ic.erickgs.dcdt.actionconsumer.application.application;

import br.ufrj.ic.erickgs.dcdt.actionconsumer.application.interfaces.ActionsApplication;
import br.ufrj.ic.erickgs.dcdt.actionconsumer.application.interfaces.RefrigeratorsService;
import br.ufrj.ic.erickgs.dcdt.actionconsumer.domain.dtos.actions.RefrigeratorConfigurationAction;
import org.springframework.stereotype.Service;

@Service
public class ActionsApplicationImpl implements ActionsApplication {

    private final RefrigeratorsService refrigeratorsService;

    public ActionsApplicationImpl(RefrigeratorsService refrigeratorsService) {
        this.refrigeratorsService = refrigeratorsService;
    }

    @Override
    public void execute(RefrigeratorConfigurationAction action) {
        refrigeratorsService.setPower(action.actuator(), action.power());
    }

}
