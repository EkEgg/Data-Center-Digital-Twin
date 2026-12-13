package br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.eventbus.mappings;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.Actuator;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions.RefrigeratorConfigurationAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.eventbus.dtos.MqttRefrigeratorConfigurationActionMessage;

public class MqttMappings {

    public static String toTopic(String prefixTopic, String actuatorTypeTopic, Actuator actuator) {
        return prefixTopic + "/" + actuatorTypeTopic + "/" + actuator.name();
    }

    public static MqttRefrigeratorConfigurationActionMessage toMqttRefrigeratorConfigurationActionMessage(
            RefrigeratorConfigurationAction action
    ) {
        return new MqttRefrigeratorConfigurationActionMessage(action.power());
    }

}
