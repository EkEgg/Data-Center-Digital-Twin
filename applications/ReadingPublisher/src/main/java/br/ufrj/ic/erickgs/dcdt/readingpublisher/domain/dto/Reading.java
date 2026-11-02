package br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto;

import java.time.Instant;

public record Reading (
        String measurement,
        String sensor,
        Instant time,
        double value
) { }
