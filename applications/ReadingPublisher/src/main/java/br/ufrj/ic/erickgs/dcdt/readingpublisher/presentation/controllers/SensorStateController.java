package br.ufrj.ic.erickgs.dcdt.readingpublisher.presentation.controllers;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.application.interfaces.SensorStateApplication;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.presentation.dtos.SampleOfferDto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("sensor-states")
public class SensorStateController {

    private final SensorStateApplication sensorStateApplication;

    public SensorStateController(SensorStateApplication sensorStateApplication) {
        this.sensorStateApplication = sensorStateApplication;
    }

    @PostMapping("/offers")
    public void offer(@RequestBody SampleOfferDto sampleOffer) {
        sensorStateApplication.offer(
                sampleOffer.measurement(),
                sampleOffer.sensor(),
                sampleOffer.sample()
        );
    }
}
