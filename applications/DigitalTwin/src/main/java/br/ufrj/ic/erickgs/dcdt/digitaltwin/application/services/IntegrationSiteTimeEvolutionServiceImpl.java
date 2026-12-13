package br.ufrj.ic.erickgs.dcdt.digitaltwin.application.services;


import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces.SiteTimeEvolutionService;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site.*;
import org.apache.commons.math3.linear.Array2DRowRealMatrix;
import org.apache.commons.math3.linear.RealMatrix;
import org.apache.commons.math3.ode.FirstOrderDifferentialEquations;
import org.apache.commons.math3.ode.FirstOrderIntegrator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Service
public class IntegrationSiteTimeEvolutionServiceImpl implements SiteTimeEvolutionService {

    private final FirstOrderIntegrator firstOrderIntegrator;
    private final Logger logger = LoggerFactory.getLogger(IntegrationSiteTimeEvolutionServiceImpl.class);

    public IntegrationSiteTimeEvolutionServiceImpl(FirstOrderIntegrator firstOrderIntegrator) {
        this.firstOrderIntegrator = firstOrderIntegrator;
    }

    private record EquationMappings(
            int n,
            double[][] A,
            double[] b,
            double[] y0,
            List<Zone> orderedZones
    ) { }

    private static EquationMappings makeEquationMappings(Site site) {

        int n = site.zones().size();

        double[][] A = new double[n][n];
        double[] b = new double[n];

        double[] y0 = new double[n];

        List<Zone> orderedZones = site.zones().stream().toList();

        Map<String, Integer> zoneIndexById = IntStream.range(0, n)
                .boxed()
                .collect(Collectors.toMap(i -> orderedZones.get(i).id(), i -> i));

        for (int i = 0; i < orderedZones.size(); i++) {
            Zone zone = orderedZones.get(i);
            A[i][i] = -zone.heatTransferFactorWithOutside();
            b[i] = zone.heatTransferFactorWithOutside() * site.outsideTemperature();
            y0[i] = zone.temperature();
        }

        site.heatTransfersFromRacks().forEach(transfer -> {
            int i = zoneIndexById.get(transfer.zone().id());
            Rack rack = transfer.source();
            b[i] += transfer.factor() * rack.recyclingFactor() * rack.power();
        });

        site.heatTransfersFromRefrigerators().forEach(transfer -> {
            int i = zoneIndexById.get(transfer.zone().id());
            Refrigerator refrigerator = transfer.source();
            b[i] += transfer.factor() * refrigerator.power();
        });

        site.heatTransfersFromZones().forEach(transfer -> {
            int i = zoneIndexById.get(transfer.zone().id());
            int j = zoneIndexById.get(transfer.source().id());
            A[i][i] -= transfer.factor();
            A[i][j] += transfer.factor();
        });

        for (int i = 0; i < n; i++) {
            Zone zone = orderedZones.get(i);
            for (int j = 0; j < n; j++) {
                A[i][j] /= zone.heatCapacity();
            }
            b[i] /= zone.heatCapacity();
        }

        return new EquationMappings(n, A, b, y0, orderedZones);
    }

    private static FirstOrderDifferentialEquations makeEquations(int n, double[][] A, double[] b) {

        RealMatrix matA = new Array2DRowRealMatrix(A);

        return new FirstOrderDifferentialEquations() {

            @Override
            public int getDimension() {
                return n;
            }

            @Override
            public void computeDerivatives(double t, double[] y, double[] dyDx) {
                double[] Ay = matA.operate(y);
                for (int i = 0; i < dyDx.length; i++) {
                    dyDx[i] = Ay[i] + b[i];
                }
            }
        };
    }

    @Override
    public Site evolve(Site site, Duration deltaTime) {

        EquationMappings equationMappings = makeEquationMappings(site);

        int n = equationMappings.n;
        double[][] A = equationMappings.A;
        double[] b = equationMappings.b;
        double[] y0 = equationMappings.y0;
        List<Zone> orderedZones = equationMappings.orderedZones;

        FirstOrderDifferentialEquations equations = makeEquations(n, A, b);

        double[] y = new double[n];
        double deltaT = deltaTime.toNanos() / 1e9;
        logger.info("Integrating for T(0)={} and dt={}.", y0, deltaT);

        firstOrderIntegrator.integrate(equations, 0, y0, deltaT, y);

        logger.info("Got T(dt)={}.", y);

        Map<String, Zone> newZonesById = IntStream.range(0, n).boxed()
                .map(i -> {
                    Zone zone = orderedZones.get(i);
                    return new Zone(
                            zone.id(),
                            y[i],
                            zone.heatCapacity(),
                            zone.heatTransferFactorWithOutside()
                    );
                })
                .collect(Collectors.toMap(Zone::id, z -> z));

        return new Site(
                site.time().plus(deltaTime),
                site.outsideTemperature(),
                newZonesById.values(),
                site.racks(),
                site.refrigerators(),
                site.heatTransfersFromRacks().stream()
                        .map(t -> new HeatTransfer<>(
                                t.source(),
                                newZonesById.get(t.zone().id()),
                                t.factor()
                        )).toList(),
                site.heatTransfersFromRefrigerators().stream()
                        .map(t -> new HeatTransfer<>(
                                t.source(),
                                newZonesById.get(t.zone().id()),
                                t.factor()
                        )).toList(),
                site.heatTransfersFromZones().stream()
                        .map(t -> new HeatTransfer<>(
                                newZonesById.get(t.source().id()),
                                newZonesById.get(t.zone().id()),
                                t.factor()
                        )).toList()
        );
    }
}
