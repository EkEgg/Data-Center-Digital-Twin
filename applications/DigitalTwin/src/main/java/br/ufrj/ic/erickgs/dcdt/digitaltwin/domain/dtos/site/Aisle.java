package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions.DehumidifierConfigurationAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions.HumidifierConfigurationAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions.VentilatorConfigurationAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.sitespecification.AisleSpecification;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.sitespecification.RackSpecification;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.MaintenanceAction;

import java.util.*;

public record Aisle (
        AisleSpecification specification,
        Collection<Rack> racks,
        Optional<Double> temperature,
        Optional<Double> humidity
) {
    public double getMinTemperature() {
        return racks.stream()
                .map(Rack::specification)
                .map(RackSpecification::minTemperature)
                .mapToDouble(x -> x)
                .max()
                .orElseThrow();
    }

    public double getMaxTemperature() {
        return racks.stream()
                .map(Rack::specification)
                .map(RackSpecification::maxTemperature)
                .mapToDouble(x -> x)
                .min()
                .orElseThrow();
    }

    public double getTargetMinTemperature() {
        return racks.stream()
                .map(Rack::specification)
                .map(RackSpecification::targetMinTemperature)
                .mapToDouble(x -> x)
                .min()
                .orElseThrow();
    }

    public double getMinHumidity() {
        return racks.stream()
                .map(Rack::specification)
                .map(RackSpecification::minHumidity)
                .mapToDouble(x -> x)
                .max()
                .orElseThrow();
    }

    public double getMaxHumidity() {
        return racks.stream()
                .map(Rack::specification)
                .map(RackSpecification::maxHumidity)
                .mapToDouble(x -> x)
                .min()
                .orElseThrow();
    }

    public Collection<MaintenanceAction> getMaintenanceActions() {

        Collection<MaintenanceAction> actions = new ArrayList<>();

        temperature.ifPresent(temperature -> {

            double minTemperature = getMinTemperature();
            double maxTemperature = getMaxTemperature();

            double necessaryTemperatureDelta = 0;

            if (temperature < minTemperature) {
                necessaryTemperatureDelta = minTemperature - temperature;
            } else if (temperature > maxTemperature) {
                necessaryTemperatureDelta = maxTemperature - temperature;
            }

            if (necessaryTemperatureDelta != 0) {
                actions.add(new VentilatorConfigurationAction(
                        specification.ventilator(),
                        -necessaryTemperatureDelta * 0.8
                ));
                return;
            }

            double targetMinTemperature = getTargetMinTemperature();

            double necessaryTemperatureDeltaForTarget = temperature < targetMinTemperature
                    ? targetMinTemperature - temperature : 0;

            if (necessaryTemperatureDeltaForTarget != 0) {
                actions.add(new VentilatorConfigurationAction(
                        specification.ventilator(),
                        -necessaryTemperatureDeltaForTarget * 0.1
                ));
            }
        });

        humidity.ifPresent(humidity -> {

            double minHumidity = getMinHumidity();
            double maxHumidity = getMaxHumidity();

            if (humidity < minHumidity) {
                actions.add(new HumidifierConfigurationAction(specification.humidifier(), true));
                actions.add(new DehumidifierConfigurationAction(specification.dehumidifier(), false));
            } else if (humidity > maxHumidity) {
                actions.add(new DehumidifierConfigurationAction(specification.dehumidifier(), true));
                actions.add(new HumidifierConfigurationAction(specification.humidifier(), false));
            }
        });

        return actions;
    }
}
