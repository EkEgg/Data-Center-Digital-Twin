package br.ufrj.ic.erickgs.dcdt.actionconsumer.infra.eventbus.configurations;

import br.ufrj.ic.erickgs.dcdt.actionconsumer.application.interfaces.ActionsApplication;
import br.ufrj.ic.erickgs.dcdt.actionconsumer.infra.eventbus.callbacks.MqttConsumerCallback;
import br.ufrj.ic.erickgs.dcdt.actionconsumer.infra.eventbus.handlers.MqttConsumerMessageHandler;
import org.eclipse.paho.mqttv5.client.*;
import org.eclipse.paho.mqttv5.client.persist.MemoryPersistence;
import org.eclipse.paho.mqttv5.common.MqttException;
import org.eclipse.paho.mqttv5.common.MqttSubscription;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MqttConsumerConfiguration {

    @Value("${mqtt-consumer.broker}")
    private String broker;

    @Value("${mqtt-consumer.client-id}")
    private String clientId;

    @Value("${mqtt-consumer.prefix-topic}")
    private String prefixTopic;

    @Value("${mqtt-consumer.qos}")
    private int qualityOfService;

    private MqttClient makeBaseMqttClient() throws MqttException {
        return new MqttClient(broker, clientId, new MemoryPersistence());
    }

    private MqttConnectionOptions makeMqttConnectionOptions() {
        return new MqttConnectionOptionsBuilder()
                .automaticReconnect(true)
                .cleanStart(true)
                .build();
    }

    private MqttSubscription makeMqttSubscription() {
        String topicFilter = prefixTopic + "/+/#";
        return new MqttSubscription(
                topicFilter,
                qualityOfService
        );
    }

    @Bean
    public MqttConsumerMessageHandler makeMqttConsumerMessageHandler(ApplicationContext context) {
        ActionsApplication actionsApplication = context.getBean(ActionsApplication.class);
        return new MqttConsumerMessageHandler(prefixTopic, actionsApplication);
    }

    @Bean
    public MqttClient makeMqttClient(ApplicationContext context) throws MqttException {

        MqttClient client = makeBaseMqttClient();
        MqttConnectionOptions options = makeMqttConnectionOptions();

        MqttSubscription subscription = makeMqttSubscription();
        MqttConsumerMessageHandler messageHandler = context.getBean(MqttConsumerMessageHandler.class);

        MqttCallback callback = new MqttConsumerCallback(client, subscription, messageHandler);
        client.setCallback(callback);

        client.connect(options);
        return client;
    }
}
