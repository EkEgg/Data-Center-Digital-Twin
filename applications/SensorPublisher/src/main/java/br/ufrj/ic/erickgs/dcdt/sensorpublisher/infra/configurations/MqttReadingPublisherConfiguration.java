package br.ufrj.ic.erickgs.dcdt.sensorpublisher.infra.configurations;

import br.ufrj.ic.erickgs.dcdt.sensorpublisher.infra.publishers.MqttReadingPublisherImpl;
import br.ufrj.ic.erickgs.dcdt.sensorpublisher.infra.wrappers.MqttClientReadyCheckWrapper;
import org.eclipse.paho.mqttv5.client.MqttClient;
import org.eclipse.paho.mqttv5.client.MqttConnectionOptions;
import org.eclipse.paho.mqttv5.client.MqttConnectionOptionsBuilder;
import org.eclipse.paho.mqttv5.client.persist.MemoryPersistence;
import org.eclipse.paho.mqttv5.common.MqttException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MqttReadingPublisherConfiguration {

    @Value("${mqtt-publisher.broker.host}")
    private String brokerHost;

    @Value("${mqtt-publisher.broker.port}")
    private int brokerPort;

    @Value("${mqtt-publisher.broker.protocol}")
    private String brokerProtocol;

    @Value("${mqtt-publisher.client-id}")
    private String clientId;

    @Value("${mqtt-publisher.topic}")
    private String topic;

    @Value("${mqtt-publisher.qos}")
    private int qualityOfService;

    private MqttClient makeMqttClient() throws MqttException {
        String serverUri = brokerProtocol + "://" + brokerHost + ":" + brokerPort;
        return new MqttClient(serverUri, clientId, new MemoryPersistence());
    }

    private MqttConnectionOptions makeMqttConnectionOptions() {
        return new MqttConnectionOptionsBuilder()
                .automaticReconnect(true)
                .build();
    }

    public MqttClientReadyCheckWrapper makeMqttClientReadyCheckWrapper() throws MqttException {
        return new MqttClientReadyCheckWrapper(
                makeMqttClient(),
                makeMqttConnectionOptions()
        );
    }

    @Bean
    public MqttReadingPublisherImpl makeMqttReadingPublisherImpl() throws MqttException {
        MqttClientReadyCheckWrapper mqttClientWrapper = makeMqttClientReadyCheckWrapper();
        return new MqttReadingPublisherImpl(mqttClientWrapper, topic, qualityOfService);
    }
}
