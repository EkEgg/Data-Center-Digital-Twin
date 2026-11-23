package br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.eventbus.dtos;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.eventbus.interfaces.MqttActionMessage;

public record MqttVentilatorConfigurationActionMessage(
        double airSupplyDelta
) implements MqttActionMessage { }
