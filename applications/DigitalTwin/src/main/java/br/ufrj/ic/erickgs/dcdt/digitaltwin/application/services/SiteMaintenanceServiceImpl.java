package br.ufrj.ic.erickgs.dcdt.digitaltwin.application.services;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces.GlobalParametersRepository;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces.SiteEvolutionModelService;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.GlobalParameters;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions.RefrigeratorConfigurationAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site.Rack;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site.Site;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.MaintenanceAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.SiteMaintenanceService;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;

@Service
public class SiteMaintenanceServiceImpl implements SiteMaintenanceService {

    private final GlobalParametersRepository globalParametersRepository;
    private final SiteEvolutionModelService siteEvolutionModelService;

    public SiteMaintenanceServiceImpl(
            GlobalParametersRepository globalParametersRepository,
            SiteEvolutionModelService siteEvolutionModelService
    ) {
        this.globalParametersRepository = globalParametersRepository;
        this.siteEvolutionModelService = siteEvolutionModelService;
    }

    @Override
    public Collection<MaintenanceAction> getMaintenanceActions(Site site) {

        GlobalParameters parameters = globalParametersRepository.getLatestGlobalParameters();

        Collection<MaintenanceAction> actions = new ArrayList<>();

        site.zones().forEach(zone -> {

            if (zone.racks().isEmpty()) return;

            double maxTemperature = zone.racks().stream().mapToDouble(Rack::maxTemperature).min().getAsDouble();
            double minTemperature = zone.racks().stream().mapToDouble(Rack::minTemperature).max().getAsDouble();

            double targetTemperature = zone.targetTemperature();
            Duration targetDeltaTime = parameters.nonCriticalTimeTargetTime();

            if (zone.temperature() > maxTemperature) {
                targetTemperature = maxTemperature - parameters.temperatureSafetyMargin();
                targetDeltaTime = parameters.criticalTargetTime();
            } else if (zone.temperature() < minTemperature) {
                targetTemperature = minTemperature + parameters.temperatureSafetyMargin();
                targetDeltaTime = parameters.criticalTargetTime();
            }

            double targetRefrigeratorPower = siteEvolutionModelService.getCoolingByTemperatureAndTime(
                    zone,
                    site,
                    targetTemperature,
                    site.time().plus(targetDeltaTime)
            );

            if (targetRefrigeratorPower < zone.refrigerator().minPower()) {
                targetRefrigeratorPower = 0;
            } else if (targetRefrigeratorPower > zone.refrigerator().maxPower()) {
                targetRefrigeratorPower = zone.refrigerator().maxPower();
            }

            actions.add(new RefrigeratorConfigurationAction(
                    zone.refrigerator().powerActuator(),
                    targetRefrigeratorPower
            ));
        });

        return actions;
    }
}
