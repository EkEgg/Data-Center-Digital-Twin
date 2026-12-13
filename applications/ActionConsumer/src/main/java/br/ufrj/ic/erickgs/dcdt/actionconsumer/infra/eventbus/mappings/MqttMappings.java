package br.ufrj.ic.erickgs.dcdt.actionconsumer.infra.eventbus.mappings;

import br.ufrj.ic.erickgs.dcdt.actionconsumer.domain.dtos.Actuator;
import br.ufrj.ic.erickgs.dcdt.actionconsumer.domain.dtos.actions.RefrigeratorConfigurationAction;
import br.ufrj.ic.erickgs.dcdt.actionconsumer.domain.enums.ActuatorType;
import br.ufrj.ic.erickgs.dcdt.actionconsumer.infra.eventbus.dtos.actions.MqttRefrigeratorConfigurationActionMessage;

public final class MqttMappings {

    private record TopicParts(String actuatorTypeSubtopic, String nameSubtopic) { }

    private static TopicParts toTopicParts(String topic, String prefixTopic)
    {
        if (!topic.startsWith(prefixTopic + "/")) {
            throw new IllegalArgumentException("Topic must be a subtopic of the prefix topic.");
        }

        topic = topic.substring(prefixTopic.length() + 1);

        String[] parts = topic.split("/", 2);

        if (parts.length < 2) {
            throw new IllegalArgumentException(
                    "Topic must have at least two levels of hierarchy under the prefix topic."
            );
        }

        return new TopicParts(parts[0], parts[1]);
    }

    public static ActuatorType toActuatorType(String topic, String prefixTopic) {

        String actuatorTypeSubtopic = toTopicParts(topic, prefixTopic).actuatorTypeSubtopic();

        return switch (actuatorTypeSubtopic) {
            case "refrigerators" -> ActuatorType.REFRIGERATOR;
            default -> throw new IllegalArgumentException("Actuator type subtopic has no matching type.");
        };
    }

    public static String toActuatorName(String topic, String prefixTopic) {
        return toTopicParts(topic, prefixTopic).nameSubtopic();
    }

    public static RefrigeratorConfigurationAction toRefrigeratorConfigurationAction(
            Actuator refrigerator,
            MqttRefrigeratorConfigurationActionMessage message
    ) {
        return new RefrigeratorConfigurationAction(
                refrigerator,
                message.power()
        );
    }

}
