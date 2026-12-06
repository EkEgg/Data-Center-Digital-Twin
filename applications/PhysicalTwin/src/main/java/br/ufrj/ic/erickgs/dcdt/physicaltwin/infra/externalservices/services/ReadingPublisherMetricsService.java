package br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.externalservices.services;

import br.ufrj.ic.erickgs.dcdt.physicaltwin.application.interfaces.MetricsService;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.domain.dtos.Site;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.externalservices.readingpublisher.ReadingPublisherClient;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.externalservices.readingpublisher.constants.ReadingPublisherConstants;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.externalservices.readingpublisher.dtos.SampleOfferDto;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.externalservices.readingpublisher.dtos.SensorDto;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.externalservices.readingpublisher.enums.Measurement;
import org.springframework.stereotype.Service;

@Service
public class ReadingPublisherMetricsService implements MetricsService {

    private final ReadingPublisherClient readingPublisherClient;

    public ReadingPublisherMetricsService(ReadingPublisherClient readingPublisherClient) {
        this.readingPublisherClient = readingPublisherClient;
    }

    @Override
    public void emit(Site site) {

        readingPublisherClient.postSensorStateOffer(new SampleOfferDto(
                new SensorDto(
                        Measurement.TEMPERATURE,
                        ReadingPublisherConstants.OUTSIDE_SENSOR_NAME
                ),
                site.outsideTemperature()
        ));

        site.zones().forEach(zone ->
            readingPublisherClient.postSensorStateOffer(new SampleOfferDto(
                    new SensorDto(
                            Measurement.TEMPERATURE,
                            zone.id()
                    ),
                    zone.temperature()
            ))
        );

        site.racks().forEach(rack ->
            readingPublisherClient.postSensorStateOffer(new SampleOfferDto(
                    new SensorDto(
                            Measurement.POWER,
                            rack.id()
                    ),
                    rack.power()
            ))
        );

        site.refrigerators().forEach(refrigerator ->
                readingPublisherClient.postSensorStateOffer(new SampleOfferDto(
                        new SensorDto(
                                Measurement.POWER,
                                refrigerator.id()
                        ),
                        refrigerator.power()
                ))
        );
    }
}
