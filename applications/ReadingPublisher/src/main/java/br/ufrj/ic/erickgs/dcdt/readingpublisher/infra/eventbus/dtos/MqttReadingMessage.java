package br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.eventbus.dtos;

import java.time.Instant;

public record MqttReadingMessage (
        Instant time,
        double value
) { }
