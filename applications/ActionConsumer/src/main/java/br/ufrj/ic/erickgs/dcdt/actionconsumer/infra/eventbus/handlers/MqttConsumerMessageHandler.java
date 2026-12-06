package br.ufrj.ic.erickgs.dcdt.actionconsumer.infra.eventbus.handlers;

import br.ufrj.ic.erickgs.dcdt.actionconsumer.domain.dtos.Actuator;
import br.ufrj.ic.erickgs.dcdt.actionconsumer.domain.enums.ActuatorType;
import br.ufrj.ic.erickgs.dcdt.actionconsumer.infra.eventbus.dtos.MqttActionMessage;
import br.ufrj.ic.erickgs.dcdt.actionconsumer.infra.eventbus.mappings.MqttMappings;
import org.eclipse.paho.mqttv5.client.IMqttMessageListener;
import org.eclipse.paho.mqttv5.common.MqttMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.task.AsyncTaskExecutor;
import org.springframework.core.task.SimpleAsyncTaskExecutor;
import tools.jackson.databind.json.JsonMapper;

import java.nio.charset.StandardCharsets;

public class MqttConsumerMessageHandler implements IMqttMessageListener {

    private final String prefixTopic;

    private final AsyncTaskExecutor taskExecutor;
    private final JsonMapper jsonMapper;

    private final Logger logger = LoggerFactory.getLogger(MqttConsumerMessageHandler.class);

    public MqttConsumerMessageHandler(String prefixTopic) {

        this.prefixTopic = prefixTopic;

        SimpleAsyncTaskExecutor asyncExecutor = new SimpleAsyncTaskExecutor();
        asyncExecutor.setVirtualThreads(true);
        this.taskExecutor = asyncExecutor;

        this.jsonMapper = new JsonMapper();
    }

    private void handleMessage(String topic, MqttMessage message) {

        byte[] messageBytes = message.getPayload();
        String messageString = new String(messageBytes, StandardCharsets.UTF_8);

        ActuatorType actuatorType = MqttMappings.toActuatorType(topic, prefixTopic);
        String actuatorName = MqttMappings.toActuatorName(topic, prefixTopic);

        Actuator actuator = new Actuator(actuatorType, actuatorName);

        logger.info(
                "Actuator {}:{} received an action.",
                actuator.type(),
                actuator.name()
        );

        MqttActionMessage actionMessage = jsonMapper.readValue(messageString, MqttActionMessage.class);


    }

    @Override
    public void messageArrived(String topic, MqttMessage message) {
        taskExecutor.execute(() -> handleMessage(topic, message));
    }
}
