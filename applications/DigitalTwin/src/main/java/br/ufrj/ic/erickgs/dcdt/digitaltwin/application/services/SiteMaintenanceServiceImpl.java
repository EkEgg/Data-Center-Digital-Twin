package br.ufrj.ic.erickgs.dcdt.digitaltwin.application.services;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.Actuator;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions.RefrigeratorConfigurationAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site.Site;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.MaintenanceAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.SiteMaintenanceService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

@Service
public class SiteMaintenanceServiceImpl implements SiteMaintenanceService {

    @Override
    public Collection<MaintenanceAction> getMaintenanceActions(Site site) {
        return List.of(new RefrigeratorConfigurationAction(
                new Actuator("TEST"),
                123
        ));
    }
}
