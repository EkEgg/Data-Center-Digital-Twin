package br.ufrj.ic.erickgs.dcdt.readingconsumer.domain.dtos;

import java.time.Instant;

public record Reading (
        Measurement measurement,
        Sensor origin,
        Instant time,
        double value
) { }
