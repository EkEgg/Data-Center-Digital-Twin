package br.ufrj.ic.erickgs.dcdt.digitaltwin.application.services;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.dtos.Reading;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces.ReadingRepository;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces.SiteSpecificationRepository;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.Sensor;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site.Aisle;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site.Rack;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site.Site;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.sitespecification.AisleSpecification;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.sitespecification.SiteSpecification;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.SiteStateService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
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
                siteSpecification.aisles().stream().map(AisleSpecification::temperatureSensor),
                siteSpecification.aisles().stream().map(AisleSpecification::humiditySensor)
        ).toList();

        Collection<Reading> temperatureReadings = readingRepository.getLatestTemperatureReadings(sensors);
        Collection<Reading> humidityReadings = readingRepository.getLatestHumidityReadings(sensors);

        Map<Sensor, Double> temperaturesBySensor = temperatureReadings.stream()
                .collect(Collectors.toMap(Reading::sensor, Reading::value));
        Map<Sensor, Double> humiditiesBySensor = humidityReadings.stream()
                .collect(Collectors.toMap(Reading::sensor, Reading::value));

        return new Site(
                siteSpecification,
                siteSpecification.aisles().stream().map(aisleSpecification -> new Aisle(
                        aisleSpecification,
                        aisleSpecification.racks().stream().map(Rack::new).toList(),
                        Optional.ofNullable(temperaturesBySensor.get(aisleSpecification.temperatureSensor())),
                        Optional.ofNullable(humiditiesBySensor.get(aisleSpecification.humiditySensor()))
                )).toList()
        );
    }

}
