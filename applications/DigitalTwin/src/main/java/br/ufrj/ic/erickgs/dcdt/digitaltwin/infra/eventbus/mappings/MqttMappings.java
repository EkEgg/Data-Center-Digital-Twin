package br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.eventbus.mappings;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.Actuator;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions.DehumidifierConfigurationAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions.HumidifierConfigurationAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions.VentilatorConfigurationAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.eventbus.dtos.MqttDehumidifierConfigurationActionMessage;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.eventbus.dtos.MqttHumidifierConfigurationActionMessage;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.eventbus.dtos.MqttVentilatorConfigurationActionMessage;

public class MqttMappings {

    public static String toTopic(String prefixTopic, String actuatorTypeTopic, Actuator actuator) {
        return prefixTopic + "/" + actuatorTypeTopic + "/" + actuator.name();
    }

    public static MqttDehumidifierConfigurationActionMessage toMqttDehumidifierConfigurationActionMessage(
            DehumidifierConfigurationAction action
    ) {
        return new MqttDehumidifierConfigurationActionMessage(action.enable());
    }

    public static MqttHumidifierConfigurationActionMessage toMqttHumidifierConfigurationActionMessage(
            HumidifierConfigurationAction action
    ) {
        return new MqttHumidifierConfigurationActionMessage(action.enable());
    }

    public static MqttVentilatorConfigurationActionMessage toMqttVentilatorConfigurationActionMessage(
            VentilatorConfigurationAction action
    ) {
        return new MqttVentilatorConfigurationActionMessage(action.airSupplyDelta());
    }

}
