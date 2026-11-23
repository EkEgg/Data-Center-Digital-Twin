package br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto;

import java.time.Instant;

public record Reading (
        Sensor sensor,
        Instant time,
        double value
) { }
