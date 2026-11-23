package br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.enums.Measurement;

public record Sensor (
    Measurement measurement,
    String name
) { }
