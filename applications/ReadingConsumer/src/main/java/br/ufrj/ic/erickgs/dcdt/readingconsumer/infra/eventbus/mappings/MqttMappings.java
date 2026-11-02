package br.ufrj.ic.erickgs.dcdt.readingconsumer.infra.eventbus.mappings;

import br.ufrj.ic.erickgs.dcdt.readingconsumer.domain.dtos.Reading;
import br.ufrj.ic.erickgs.dcdt.readingconsumer.infra.eventbus.dtos.MqttReadingMessage;

public final class MqttMappings {

    public static Reading toReading(String prefixTopic, String topic, MqttReadingMessage message) {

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

        String measurement = parts[0];
        String origin = parts[1];

        return new Reading(
                measurement,
                origin,
                message.time(),
                message.value()
        );
    }
}
