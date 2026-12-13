package br.ufrj.ic.erickgs.dcdt.digitaltwin.application.services;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.dtos.Reading;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces.ReadingRepository;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces.SiteParametersRepository;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces.SiteSpecificationRepository;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.Sensor;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.SiteParameter;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site.*;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.sitespecification.RackSpecification;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.sitespecification.RefrigeratorSpecification;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.sitespecification.SiteSpecification;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.sitespecification.ZoneSpecification;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.SiteStateService;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class SiteStateServiceImpl implements SiteStateService {

    private final SiteSpecificationRepository siteSpecificationRepository;
    private final SiteParametersRepository siteParametersRepository;
    private final ReadingRepository readingRepository;

    public SiteStateServiceImpl(
            SiteSpecificationRepository siteSpecificationRepository,
            SiteParametersRepository siteParametersRepository,
            ReadingRepository readingRepository
    ) {
        this.siteSpecificationRepository = siteSpecificationRepository;
        this.siteParametersRepository = siteParametersRepository;
        this.readingRepository = readingRepository;
    }

    @Override
    public Site getCurrentState() {

        SiteSpecification siteSpecification = siteSpecificationRepository.getSiteSpecification();

        Collection<Sensor> sensors = new ArrayList<>();
        Collection<String> parameterNames = new ArrayList<>();

        sensors.add(siteSpecification.outsideTemperatureSensor());

        siteSpecification.zones().forEach(zone -> {

            sensors.add(zone.temperatureSensor());
            sensors.add(zone.refrigerator().powerSensor());
            sensors.addAll(zone.racks().stream().map(RackSpecification::powerSensor).toList());

            parameterNames.add(zone.heatCapacityParameterName());
            parameterNames.add(zone.heatTransferFactorWithOutsideParameterName());
            parameterNames.add(zone.refrigerator().effectFactorParameterName());
            parameterNames.addAll(zone.racks().stream().map(RackSpecification::recyclingFactorParameterName).toList());
        });

        Collection<SiteParameter> parameters = siteParametersRepository.getLatestParameters(parameterNames);
        Map<String, SiteParameter> parametersByName = parameters.stream()
                .collect(Collectors.toMap(
                        SiteParameter::name,
                        p -> p
                ));

        Collection<Reading> temperatureReadings = readingRepository.getLatestTemperatureReadings(sensors);
        Collection<Reading> powerReadings = readingRepository.getLatestPowerReadings(sensors);

        Map<Sensor, Double> temperaturesBySensor = temperatureReadings.stream()
                .collect(Collectors.toMap(Reading::sensor, Reading::value));
        Map<Sensor, Double> powersBySensor = powerReadings.stream()
                .collect(Collectors.toMap(Reading::sensor, Reading::value));

        double oustideTemperature = temperaturesBySensor.get(siteSpecification.outsideTemperatureSensor());

        Collection<Zone> zones = siteSpecification.zones().stream()
                .map(zoneSpecification -> new Zone(
                        zoneSpecification.id(),
                        temperaturesBySensor.get(zoneSpecification.temperatureSensor()),
                        parametersByName.get(zoneSpecification.heatCapacityParameterName()).value(),
                        parametersByName.get(zoneSpecification.heatTransferFactorWithOutsideParameterName()).value(),
                        zoneSpecification.targetTemperature(),
                        new Refrigerator(
                                zoneSpecification.refrigerator().id(),
                                powersBySensor.get(zoneSpecification.refrigerator().powerSensor()),
                                zoneSpecification.refrigerator().maxPower(),
                                zoneSpecification.refrigerator().minPower(),
                                parametersByName.get(zoneSpecification.refrigerator().effectFactorParameterName()).value(),
                                zoneSpecification.refrigerator().powerActuator()
                        ),
                        zoneSpecification.racks().stream()
                                .map(rackSpecification -> new Rack(
                                        rackSpecification.id(),
                                        powersBySensor.get(rackSpecification.powerSensor()),
                                        parametersByName.get(rackSpecification.recyclingFactorParameterName()).value(),
                                        rackSpecification.maxTemperature(),
                                        rackSpecification.minTemperature()
                                ))
                                .toList()
                ))
                .toList();

        return new Site(
                Instant.now(),
                oustideTemperature,
                zones
        );
    }

}
