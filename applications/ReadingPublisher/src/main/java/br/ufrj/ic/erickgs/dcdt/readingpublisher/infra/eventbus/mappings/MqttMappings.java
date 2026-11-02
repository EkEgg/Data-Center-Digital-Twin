package br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.eventbus.mappings;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.Reading;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.eventbus.dtos.MqttReadingMessage;

public final class MqttMappings {

    public static String toTopic(String prefixTopic, Reading reading) {
        return prefixTopic + "/" + reading.measurement() + "/" + reading.sensor();
    }

    public static MqttReadingMessage toMqttReadingMessage(Reading reading) {
        return new MqttReadingMessage(
                reading.time(),
                reading.value()
        );
    }
}
