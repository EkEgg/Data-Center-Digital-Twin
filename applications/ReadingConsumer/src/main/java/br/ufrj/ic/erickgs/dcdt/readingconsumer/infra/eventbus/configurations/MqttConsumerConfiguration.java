package br.ufrj.ic.erickgs.dcdt.readingconsumer.infra.eventbus.configurations;

import br.ufrj.ic.erickgs.dcdt.readingconsumer.infra.eventbus.handlers.MqttMessageHandler;
import org.eclipse.paho.mqttv5.client.MqttClient;
import org.eclipse.paho.mqttv5.client.MqttConnectionOptions;
import org.eclipse.paho.mqttv5.client.MqttConnectionOptionsBuilder;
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

    @Value("${mqtt-consumer.topic-filter}")
    private String topicFilter;

    @Value("${mqtt-consumer.qos}")
    private int qualityOfService;

    private MqttClient makeBaseMqttClient() throws MqttException {
        return new MqttClient(broker, clientId, new MemoryPersistence());
    }

    private MqttConnectionOptions makeMqttConnectionOptions() {
        return new MqttConnectionOptionsBuilder()
                .automaticReconnect(true)
                .build();
    }

    private MqttSubscription makeMqttSubscription() {
        return new MqttSubscription(
                topicFilter,
                qualityOfService
        );
    }

    @Bean
    public MqttClient makeMqttClient(ApplicationContext context) throws MqttException {

        MqttClient client = makeBaseMqttClient();
        MqttConnectionOptions options = makeMqttConnectionOptions();
        MqttSubscription[] subscription = { makeMqttSubscription() };
        MqttMessageHandler[] messageHandler = { context.getBean(MqttMessageHandler.class) };

        client.connect(options);
        client.subscribe(subscription, messageHandler);
        return client;
    }
}
