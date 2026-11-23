package br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.eventbus.publishers;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces.MaintenanceActionPublisher;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions.DehumidifierConfigurationAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions.HumidifierConfigurationAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.actions.VentilatorConfigurationAction;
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
    private final String humidifiersSubtopic;
    private final String dehumidifiersSubtopic;

    public MqttMaintenanceActionPublisherImpl(
            MqttClient mqttClient,
            int qualityOfService,
            String prefixTopic,
            String ventilatorsSubtopic,
            String humidifiersSubtopic,
            String dehumidifiersSubtopic
    ) {
        this.mqttClient = mqttClient;
        this.prefixTopic = prefixTopic;
        this.ventilatorsSubtopic = ventilatorsSubtopic;
        this.humidifiersSubtopic = humidifiersSubtopic;
        this.dehumidifiersSubtopic = dehumidifiersSubtopic;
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
    public void publish(VentilatorConfigurationAction action) {
        String topic = MqttMappings.toTopic(prefixTopic, ventilatorsSubtopic, action.actuator());
        MqttActionMessage message = MqttMappings.toMqttVentilatorConfigurationActionMessage(action);
        publish(topic, message);
    }

    @Override
    public void publish(HumidifierConfigurationAction action) {
        String topic = MqttMappings.toTopic(prefixTopic, humidifiersSubtopic, action.actuator());
        MqttActionMessage message = MqttMappings.toMqttHumidifierConfigurationActionMessage(action);
        publish(topic, message);
    }

    @Override
    public void publish(DehumidifierConfigurationAction action) {
        String topic = MqttMappings.toTopic(prefixTopic, dehumidifiersSubtopic, action.actuator());
        MqttActionMessage message = MqttMappings.toMqttDehumidifierConfigurationActionMessage(action);
        publish(topic, message);
    }
}
