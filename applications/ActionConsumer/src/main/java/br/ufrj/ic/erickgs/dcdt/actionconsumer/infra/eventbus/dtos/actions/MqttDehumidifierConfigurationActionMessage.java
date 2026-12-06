package br.ufrj.ic.erickgs.dcdt.actionconsumer.infra.eventbus.dtos.actions;

public record MqttDehumidifierConfigurationActionMessage(
        boolean enable
) { }
