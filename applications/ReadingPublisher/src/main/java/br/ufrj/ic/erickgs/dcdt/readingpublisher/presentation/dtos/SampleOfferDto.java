package br.ufrj.ic.erickgs.dcdt.readingpublisher.presentation.dtos;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.Sensor;

public record SampleOfferDto (
        Sensor sensor,
        double sample
) { }