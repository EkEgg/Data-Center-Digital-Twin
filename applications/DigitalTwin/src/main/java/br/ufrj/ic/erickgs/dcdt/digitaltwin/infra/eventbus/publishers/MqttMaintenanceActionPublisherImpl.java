package br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.eventbus.publishers;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces.MaintenanceActionPublisher;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions.RefrigeratorConfigurationAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.eventbus.interfaces.MqttActionMessage;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.eventbus.mappings.MqttMappings;
import org.eclipse.paho.mqttv5.client.MqttClient;
import org.eclipse.paho.mqttv5.common.MqttException;
import org.eclipse.paho.mqttv5.common.MqttMessage;
import org.eclipse.paho.mqttv5.common.packet.MqttProperties;
import tools.jackson.databind.json.JsonMapper;

import java.nio.charset.StandardCharsets;

public class MqttMaintenanceActionPublisherImpl implements MaintenanceActionPublisher, AutoCloseable {

    private final MqttClient mqttClient;
    private final int qualityOfService;

    private final String prefixTopic;
    private final String ventilatorsSubtopic;

    public MqttMaintenanceActionPublisherImpl(
            MqttClient mqttClient,
            int qualityOfService,
            String prefixTopic,
            String ventilatorsSubtopic
    ) {
        this.mqttClient = mqttClient;
        this.prefixTopic = prefixTopic;
        this.ventilatorsSubtopic = ventilatorsSubtopic;
        this.qualityOfService = qualityOfService;
    }

    private void publish(String topic, MqttActionMessage actionMessage) {
        try {
            JsonMapper mapper = new JsonMapper();
            String readingMessageJson = mapper.writeValueAsString(actionMessage);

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

    @Override
    public void publish(RefrigeratorConfigurationAction action) {
        String topic = MqttMappings.toTopic(prefixTopic, ventilatorsSubtopic, action.actuator());
        MqttActionMessage message = MqttMappings.toMqttRefrigeratorConfigurationActionMessage(action);
        publish(topic, message);
    }
}
