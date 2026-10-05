package br.ufrj.ic.erickgs.dcdt.sensorpublisher.domain.dto;

import java.time.Instant;

public record Reading (
        Instant time,
        double value
) { }
