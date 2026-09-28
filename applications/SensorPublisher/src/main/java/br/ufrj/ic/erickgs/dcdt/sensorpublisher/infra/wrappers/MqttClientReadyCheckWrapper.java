package br.ufrj.ic.erickgs.dcdt.sensorpublisher.infra.wrappers;

import org.eclipse.paho.mqttv5.client.MqttClient;
import org.eclipse.paho.mqttv5.client.MqttConnectionOptions;
import org.eclipse.paho.mqttv5.common.MqttException;

public class MqttClientReadyCheckWrapper implements AutoCloseable {

    private final MqttClient mqttClient;
    private final MqttConnectionOptions connectionOptions;

    private boolean firstConnected;

    public MqttClientReadyCheckWrapper(
            MqttClient mqttClient,
            MqttConnectionOptions connectionOptions
    ) {
        this.mqttClient = mqttClient;
        this.connectionOptions = connectionOptions;
        this.firstConnected = false;
    }

    public MqttClient getReady() throws MqttException {
        if (!firstConnected) {
            mqttClient.connect(connectionOptions);
            firstConnected = true;
        }
        return mqttClient;
    }

    @Override
    public void close() throws Exception {
        mqttClient.disconnect();
        mqttClient.close();
    }
}
