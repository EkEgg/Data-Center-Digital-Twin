package br.ufrj.ic.erickgs.dcdt.readingconsumer.infra.eventbus.dtos;

import java.time.ZonedDateTime;

public record MqttReadingMessage (
    ZonedDateTime time,
    double value
) { }
