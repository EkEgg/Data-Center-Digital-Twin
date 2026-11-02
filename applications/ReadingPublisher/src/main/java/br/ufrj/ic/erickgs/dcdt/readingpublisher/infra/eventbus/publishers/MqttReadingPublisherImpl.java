package br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.eventbus.publishers;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.application.interfaces.ReadingPublisher;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.Reading;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.eventbus.dtos.MqttReadingMessage;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.eventbus.mappings.MqttMappings;
import org.eclipse.paho.mqttv5.client.MqttClient;
import org.eclipse.paho.mqttv5.common.MqttException;
import org.eclipse.paho.mqttv5.common.MqttMessage;
import org.eclipse.paho.mqttv5.common.packet.MqttProperties;
import tools.jackson.databind.json.JsonMapper;

import java.nio.charset.StandardCharsets;


public class MqttReadingPublisherImpl implements ReadingPublisher, AutoCloseable {

    private final MqttClient mqttClient;

    private final String prefixTopic;
    private final int qualityOfService;

    public MqttReadingPublisherImpl(
            MqttClient mqttClient,
            String prefixTopic,
            int qualityOfService
    ) {
        this.mqttClient = mqttClient;
        this.prefixTopic = prefixTopic;
        this.qualityOfService = qualityOfService;
    }

    @Override
    public void publish(Reading reading) {
        try {

            String topic = MqttMappings.toTopic(prefixTopic, reading);
            MqttReadingMessage readingMessage = MqttMappings.toMqttReadingMessage(reading);

            JsonMapper mapper = new JsonMapper();
            String readingMessageJson = mapper.writeValueAsString(readingMessage);

            byte[] messageBytes = readingMessageJson.getBytes(StandardCharsets.UTF_8);
            MqttMessage message = new MqttMessage(
                    messageBytes,
                    qualityOfService,
                    false,
                    new MqttProperties()
            );

            mqttClient.publish(topic, message);
        } catch (MqttException e) {
            throw new IllegalStateException(e.getMessage(), e);
        }
    }

    @Override
    public void close() throws Exception {
        mqttClient.disconnect();
        mqttClient.close();
    }
}
