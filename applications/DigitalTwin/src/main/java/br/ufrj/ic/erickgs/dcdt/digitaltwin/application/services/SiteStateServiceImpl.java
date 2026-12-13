package br.ufrj.ic.erickgs.dcdt.digitaltwin.application.services;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.dtos.Reading;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces.ReadingRepository;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces.SiteSpecificationRepository;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.Sensor;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site.*;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.sitespecification.RackSpecification;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.sitespecification.RefrigeratorSpecification;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.sitespecification.SiteSpecification;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.sitespecification.ZoneSpecification;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.SiteStateService;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class SiteStateServiceImpl implements SiteStateService {

    private final SiteSpecificationRepository siteSpecificationRepository;
    private final ReadingRepository readingRepository;

    public SiteStateServiceImpl(
            SiteSpecificationRepository siteSpecificationRepository,
            ReadingRepository readingRepository
    ) {
        this.siteSpecificationRepository = siteSpecificationRepository;
        this.readingRepository = readingRepository;
    }

    @Override
    public Site getCurrentState() {

        SiteSpecification siteSpecification = siteSpecificationRepository.getSiteSpecification();

        Collection<Sensor> sensors = Stream.concat(
                Stream.concat(
                        siteSpecification.refrigerators().stream().map(RefrigeratorSpecification::powerSensor),
                        siteSpecification.racks().stream().map(RackSpecification::powerSensor)
                ),
                Stream.concat(
                        siteSpecification.zones().stream().map(ZoneSpecification::temperatureSensor),
                        Stream.of(siteSpecification.outsideTemperatureSensor())
                )
        ).toList();

        Collection<Reading> temperatureReadings = readingRepository.getLatestTemperatureReadings(sensors);
        Collection<Reading> powerReadings = readingRepository.getLatestPowerReadings(sensors);

        Map<Sensor, Double> temperaturesBySensor = temperatureReadings.stream()
                .collect(Collectors.toMap(Reading::sensor, Reading::value));
        Map<Sensor, Double> powersBySensor = powerReadings.stream()
                .collect(Collectors.toMap(Reading::sensor, Reading::value));

        Map<String, Zone> zoneById = siteSpecification.zones().stream()
                .map(zoneSpecification -> new Zone(
                        zoneSpecification.id(),
                        temperaturesBySensor.get(zoneSpecification.temperatureSensor()),
                        zoneSpecification.heatCapacity(),
                        zoneSpecification.heatTransferFactorWithOutside()
                ))
                .collect(Collectors.toMap(
                        Zone::id,
                        z -> z
                ));

        Map<String, Rack> rackById = siteSpecification.racks().stream().map(rackSpecification -> new Rack(
                        rackSpecification.id(),
                        powersBySensor.get(rackSpecification.powerSensor()),
                        rackSpecification.recyclingFactor()
                ))
                .collect(Collectors.toMap(
                        Rack::id,
                        r -> r
                ));

        Map<String, Refrigerator> refrigeratorById = siteSpecification.refrigerators().stream().map(refrigeratorSpecification -> new Refrigerator(
                        refrigeratorSpecification.id(),
                        powersBySensor.get(refrigeratorSpecification.powerSensor()),
                        refrigeratorSpecification.maxPower(),
                        refrigeratorSpecification.powerActuator()
                ))
                .collect(Collectors.toMap(
                        Refrigerator::id,
                        r -> r
                ));

        Collection<HeatTransfer<Rack>> heatTransfersFromRacks = siteSpecification.heatTransfersFromRacks().stream()
                .map(transfer -> new HeatTransfer<Rack>(
                        rackById.get(transfer.rackId()),
                        zoneById.get(transfer.zoneId()),
                        transfer.factor()
                ))
                .toList();

        Collection<HeatTransfer<Refrigerator>> heatTransfersFromRefrigerators = siteSpecification.heatTransfersFromRefrigerators().stream()
                .map(transfer -> new HeatTransfer<Refrigerator>(
                        refrigeratorById.get(transfer.refrigeratorId()),
                        zoneById.get(transfer.zoneId()),
                        transfer.factor()
                ))
                .toList();

        Collection<HeatTransfer<Zone>> heatTransfersFromZones = siteSpecification.heatTransfersFromZones().stream()
                .map(transfer -> new HeatTransfer<Zone>(
                        zoneById.get(transfer.sourceZoneId()),
                        zoneById.get(transfer.destinationZoneId()),
                        transfer.factor()
                ))
                .toList();


        return new Site(
                Instant.now(),
                temperaturesBySensor.get(siteSpecification.outsideTemperatureSensor()),
                zoneById.values(),
                rackById.values(),
                refrigeratorById.values(),
                heatTransfersFromRacks,
                heatTransfersFromRefrigerators,
                heatTransfersFromZones
        );
    }

}
