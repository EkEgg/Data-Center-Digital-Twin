package br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.eventbus.configurations;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.eventbus.publishers.MqttMaintenanceActionPublisherImpl;
import org.eclipse.paho.mqttv5.client.MqttClient;
import org.eclipse.paho.mqttv5.client.MqttConnectionOptions;
import org.eclipse.paho.mqttv5.client.MqttConnectionOptionsBuilder;
import org.eclipse.paho.mqttv5.client.persist.MemoryPersistence;
import org.eclipse.paho.mqttv5.common.MqttException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MqttMaintenanceActionPublisherConfiguration {

    @Value("${mqtt-publisher.broker}")
    private String broker;

    @Value("${mqtt-publisher.client-id}")
    private String clientId;

    @Value("${mqtt-publisher.qos}")
    private int qualityOfService;

    @Value("${mqtt-publisher.prefix-topic}")
    private String prefixTopic;

    @Value("${mqtt-publisher.ventilators-subtopic}")
    private String ventilatorsSubtopic;

    @Value("${mqtt-publisher.humidifiers-subtopic}")
    private String humidifiersSubtopic;

    @Value("${mqtt-publisher.dehumidifiers-subtopic}")
    private String dehumidifiersSubtopic;

    private MqttClient makeMqttClient() throws MqttException {
        return new MqttClient(broker, clientId, new MemoryPersistence());
    }

    private MqttConnectionOptions makeMqttConnectionOptions() {
        return new MqttConnectionOptionsBuilder()
                .automaticReconnect(true)
                .build();
    }

    @Bean
    public MqttMaintenanceActionPublisherImpl makeMqttMaintenanceActionPublisher() throws MqttException {
        MqttClient client = makeMqttClient();
        MqttConnectionOptions options = makeMqttConnectionOptions();
        client.connect(options);
        return new MqttMaintenanceActionPublisherImpl(
                client,
                qualityOfService,
                prefixTopic,
                ventilatorsSubtopic,
                humidifiersSubtopic,
                dehumidifiersSubtopic
        );
    }
}
