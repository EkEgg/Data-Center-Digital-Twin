package br.ufrj.ic.erickgs.dcdt.readingconsumer.infra.eventbus.mappings;

import br.ufrj.ic.erickgs.dcdt.readingconsumer.domain.dtos.Measurement;
import br.ufrj.ic.erickgs.dcdt.readingconsumer.domain.dtos.Reading;
import br.ufrj.ic.erickgs.dcdt.readingconsumer.domain.dtos.Sensor;
import br.ufrj.ic.erickgs.dcdt.readingconsumer.infra.eventbus.dtos.MqttReadingMessage;

public final class MqttMappings {

    public static Reading toReading(String topic, MqttReadingMessage message) {

        String[] parts = topic.split("/", 3);

        if (parts.length < 3) {
            throw new IllegalArgumentException("Topic must have at least three levels of hierarchy.");
        }

        String measurementId = parts[1];
        String originId = parts[2];

        return new Reading(
                new Measurement(measurementId),
                new Sensor(originId),
                message.time().toInstant(),
                message.value()
        );
    }
}
