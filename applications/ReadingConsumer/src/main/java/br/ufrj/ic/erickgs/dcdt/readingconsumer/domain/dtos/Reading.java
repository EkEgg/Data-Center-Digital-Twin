package br.ufrj.ic.erickgs.dcdt.readingconsumer.domain.dtos;

import java.time.Instant;

public record Reading (
        String measurement,
        String origin,
        Instant time,
        double value
) { }
