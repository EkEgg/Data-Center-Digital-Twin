package br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.externalservices.readingpublisher.dtos;

import br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.externalservices.readingpublisher.enums.Measurement;

public record SensorDto(
        Measurement measurement,
        String name
) { }

