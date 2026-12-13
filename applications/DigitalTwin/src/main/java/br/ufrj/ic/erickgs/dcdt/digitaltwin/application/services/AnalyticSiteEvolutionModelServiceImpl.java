package br.ufrj.ic.erickgs.dcdt.digitaltwin.application.services;


import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces.SiteEvolutionModelService;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site.*;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;

@Service
public class AnalyticSiteEvolutionModelServiceImpl implements SiteEvolutionModelService {

    private record EquationMappings (
            double a,
            double b,
            double bHeat,
            double bCool
    ) { }

    private static EquationMappings getEquationMappings(Zone zone, double outsideTemperature) {

        double a = -(zone.heatTransferFactorWithOutside() / zone.heatCapacity());

        double heatFromOutside = zone.heatTransferFactorWithOutside() * outsideTemperature / zone.heatCapacity();
        double heatFromRacks = zone.racks().stream()
                .mapToDouble(rack -> rack.recyclingFactor() * rack.power())
                .sum() / zone.heatCapacity();
        double bHeat = heatFromOutside + heatFromRacks;

        double bCool = zone.refrigerator().effectFactor() * zone.refrigerator().power() / zone.heatCapacity();
        double b = bHeat - bCool;

        return new EquationMappings(a, b, bHeat, bCool);
    }

    private static Zone evolveWithTime(Zone zone, Duration deltaTime, double outsideTemperature) {

        EquationMappings mappings = getEquationMappings(zone, outsideTemperature);
        double a = mappings.a;
        double b = mappings.b;

        double T0 = zone.temperature();
        double K = T0 + (b / a);

        double dt = deltaTime.toNanos() / 1_000_000_000.0;
        double T = K * Math.exp(a * dt) - (b / a);

        return new Zone(
                zone.id(),
                T,
                zone.heatCapacity(),
                zone.heatTransferFactorWithOutside(),
                zone.targetTemperature(),
                zone.refrigerator(),
                zone.racks()
        );
    }

    @Override
    public Site evolveWithTime(Site site, Duration deltaTime) {
        return new Site(
                site.time().plus(deltaTime),
                site.outsideTemperature(),
                site.zones().stream().map(zone -> evolveWithTime(zone, deltaTime, site.outsideTemperature())).toList()
        );
    }

    @Override
    public double getCoolingByTemperatureAndTime(
            Zone zone,
            Site site,
            double targetTemperature,
            Instant targetTime
    ) {

        EquationMappings mappings = getEquationMappings(zone, site.outsideTemperature());
        double a = mappings.a;
        double bHeat = mappings.bHeat;

        double T0 = zone.temperature();
        double T = targetTemperature;
        double t = site.time().until(targetTime).toNanos() / 1_000_000_000.0;

        double bCool = (a * (T - (T0 * Math.exp(a * t))) / (Math.exp(a * t) - 1)) - bHeat;
        return (-bCool) * zone.heatCapacity() / zone.refrigerator().effectFactor();
    }
}