package br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.eventbus.mappings;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.Reading;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.eventbus.dtos.MqttReadingMessage;

public final class MqttMappings {

    public static String toTopic(String prefixTopic, Reading reading) {

        String measurementSubtopic = switch (reading.sensor().measurement()) {
            case TEMPERATURE -> "temperature";
            case HUMIDITY -> "humidity";
        };

        return prefixTopic + "/" + measurementSubtopic + "/" + reading.sensor().name();
    }

    public static MqttReadingMessage toMqttReadingMessage(Reading reading) {
        return new MqttReadingMessage(
                reading.time(),
                reading.value()
        );
    }
}
