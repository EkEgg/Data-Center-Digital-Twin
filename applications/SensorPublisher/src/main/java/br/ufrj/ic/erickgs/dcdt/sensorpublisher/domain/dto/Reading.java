package br.ufrj.ic.erickgs.dcdt.sensorpublisher.domain.dto;

import java.time.ZonedDateTime;

public record Reading (
        ZonedDateTime time,
        double value
) { }
