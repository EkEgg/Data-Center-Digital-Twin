package br.ufrj.ic.erickgs.dcdt.readingconsumer.infra.eventbus.handlers;

import br.ufrj.ic.erickgs.dcdt.readingconsumer.domain.dtos.Reading;
import br.ufrj.ic.erickgs.dcdt.readingconsumer.domain.services.ReadingDomainService;
import br.ufrj.ic.erickgs.dcdt.readingconsumer.infra.eventbus.dtos.MqttReadingMessage;
import br.ufrj.ic.erickgs.dcdt.readingconsumer.infra.eventbus.mappings.MqttMappings;
import org.eclipse.paho.mqttv5.client.IMqttMessageListener;
import org.eclipse.paho.mqttv5.common.MqttMessage;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

import java.nio.charset.StandardCharsets;

@Component
public class MqttConsumerMessageHandler implements IMqttMessageListener {

    private final ReadingDomainService readingDomainService;

    public MqttConsumerMessageHandler(ReadingDomainService readingDomainService) {
        this.readingDomainService = readingDomainService;
    }

    @Override
    public void messageArrived(String topic, MqttMessage message) {
        byte[] messageBytes = message.getPayload();
        String messageString = new String(messageBytes, StandardCharsets.UTF_8);

        JsonMapper jsonMapper = new JsonMapper();
        MqttReadingMessage readingMessage = jsonMapper.readValue(messageString, MqttReadingMessage.class);

        Reading reading = MqttMappings.toReading(topic, readingMessage);
        readingDomainService.store(reading);
    }
}
