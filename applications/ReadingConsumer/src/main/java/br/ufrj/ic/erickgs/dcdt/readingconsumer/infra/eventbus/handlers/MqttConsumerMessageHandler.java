package br.ufrj.ic.erickgs.dcdt.readingconsumer.infra.eventbus.handlers;

import br.ufrj.ic.erickgs.dcdt.readingconsumer.application.interfaces.ReadingApplication;
import br.ufrj.ic.erickgs.dcdt.readingconsumer.domain.dtos.Reading;
import br.ufrj.ic.erickgs.dcdt.readingconsumer.infra.eventbus.dtos.MqttReadingMessage;
import br.ufrj.ic.erickgs.dcdt.readingconsumer.infra.eventbus.mappings.MqttMappings;
import org.eclipse.paho.mqttv5.client.IMqttMessageListener;
import org.eclipse.paho.mqttv5.common.MqttMessage;
import tools.jackson.databind.json.JsonMapper;

import java.nio.charset.StandardCharsets;

public class MqttConsumerMessageHandler implements IMqttMessageListener {

    private final ReadingApplication readingApplication;
    private final String prefixTopic;

    public MqttConsumerMessageHandler(ReadingApplication readingApplication, String prefixTopic) {
        this.readingApplication = readingApplication;
        this.prefixTopic = prefixTopic;
    }

    @Override
    public void messageArrived(String topic, MqttMessage message) {
        byte[] messageBytes = message.getPayload();
        String messageString = new String(messageBytes, StandardCharsets.UTF_8);

        JsonMapper jsonMapper = new JsonMapper();
        MqttReadingMessage readingMessage = jsonMapper.readValue(messageString, MqttReadingMessage.class);

        Reading reading = MqttMappings.toReading(prefixTopic, topic, readingMessage);
        readingApplication.store(reading);
    }
}
