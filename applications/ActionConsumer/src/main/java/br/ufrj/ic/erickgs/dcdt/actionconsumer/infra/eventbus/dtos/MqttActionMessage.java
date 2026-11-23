package br.ufrj.ic.erickgs.dcdt.actionconsumer.infra.eventbus.dtos;

public record MqttActionMessage(
    double difference
) { }
