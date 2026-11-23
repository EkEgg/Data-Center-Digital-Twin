package br.ufrj.ic.erickgs.dcdt.actionconsumer.infra.eventbus.mappings;

public final class MqttMappings {

    public static String toActuatorName(String topic, String prefixTopic) {

        if (!topic.startsWith(prefixTopic + "/")) {
            throw new IllegalArgumentException("Topic must be a subtopic of the prefix topic.");
        }

        return topic.substring(prefixTopic.length() + 1);
    }

}
