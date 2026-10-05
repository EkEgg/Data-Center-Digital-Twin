package br.ufrj.ic.erickgs.dcdt.sensorpublisher.infra.publishers;

import br.ufrj.ic.erickgs.dcdt.sensorpublisher.application.interfaces.ReadingPublisher;
import br.ufrj.ic.erickgs.dcdt.sensorpublisher.domain.dto.Reading;
import br.ufrj.ic.erickgs.dcdt.sensorpublisher.infra.wrappers.MqttClientReadyCheckWrapper;
import org.eclipse.paho.mqttv5.client.MqttClient;
import org.eclipse.paho.mqttv5.common.MqttException;
import org.eclipse.paho.mqttv5.common.MqttMessage;
import org.eclipse.paho.mqttv5.common.packet.MqttProperties;
import tools.jackson.databind.json.JsonMapper;

import java.nio.charset.StandardCharsets;


public class MqttReadingPublisherImpl implements ReadingPublisher, AutoCloseable {

    private final MqttClientReadyCheckWrapper mqttClientWrapper;
    private final String mqttTopic;
    private final int qualityOfService;

    public MqttReadingPublisherImpl(
            MqttClientReadyCheckWrapper mqttClientWrapper,
            String mqttTopic,
            int qualityOfService
    ) {
        this.mqttClientWrapper = mqttClientWrapper;
        this.mqttTopic = mqttTopic;
        this.qualityOfService = qualityOfService;
    }

    @Override
    public void publish(Reading reading) {
        try {
            MqttClient mqttClient = mqttClientWrapper.getReady();

            JsonMapper mapper = new JsonMapper();
            String readingJson = mapper.writeValueAsString(reading);

            byte[] messageBytes = readingJson.getBytes(StandardCharsets.UTF_8);
            MqttMessage message = new MqttMessage(
                    messageBytes,
                    qualityOfService,
                    false,
                    new MqttProperties()
            );

            mqttClient.publish(mqttTopic, message);
        } catch (MqttException e) {
            throw new IllegalStateException(e.getMessage(), e);
        }
    }

    @Override
    public void close() throws Exception {
        mqttClientWrapper.close();
    }
}
