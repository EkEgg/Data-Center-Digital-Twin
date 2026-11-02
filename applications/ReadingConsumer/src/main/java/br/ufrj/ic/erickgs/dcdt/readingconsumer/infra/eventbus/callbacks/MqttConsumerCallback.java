package br.ufrj.ic.erickgs.dcdt.readingconsumer.infra.eventbus.callbacks;

import br.ufrj.ic.erickgs.dcdt.readingconsumer.infra.eventbus.handlers.MqttConsumerMessageHandler;
import org.eclipse.paho.mqttv5.client.IMqttToken;
import org.eclipse.paho.mqttv5.client.MqttCallback;
import org.eclipse.paho.mqttv5.client.MqttClient;
import org.eclipse.paho.mqttv5.client.MqttDisconnectResponse;
import org.eclipse.paho.mqttv5.common.MqttException;
import org.eclipse.paho.mqttv5.common.MqttMessage;
import org.eclipse.paho.mqttv5.common.MqttSubscription;
import org.eclipse.paho.mqttv5.common.packet.MqttProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MqttConsumerCallback implements MqttCallback {

    private final MqttClient client;

    private final MqttSubscription subscription;
    private final MqttConsumerMessageHandler messageHandler;

    private final Logger logger;

    public MqttConsumerCallback(
            MqttClient client,
            MqttSubscription subscription,
            MqttConsumerMessageHandler messageHandler
    ) {
        this.client = client;
        this.subscription = subscription;
        this.messageHandler = messageHandler;

        this.logger = LoggerFactory.getLogger(MqttConsumerCallback.class);
    }

    @Override
    public void disconnected(MqttDisconnectResponse disconnectResponse) {
        logger.error(
                "MQTT client disconnected with return code {} and reason: {}",
                disconnectResponse.getReturnCode(),
                disconnectResponse.getReasonString()
        );
        if (disconnectResponse.getException() != null) {
            logger.error("An exception has occurred.", disconnectResponse.getException());
        }
    }

    @Override
    public void connectComplete(boolean reconnect, String serverUri) {

        logger.info(
                "MQTT client {} to server {}.",
                reconnect ? "reconnected" : "connected",
                serverUri
        );

        MqttSubscription[] subscriptions = { subscription };
        MqttConsumerMessageHandler[] handlers = { messageHandler };

        try {
            client.subscribe(subscriptions, handlers);
            logger.info(
                    "MQTT client subscribed to topic {} with QoS {}.",
                    subscription.getTopic(),
                    subscription.getQos()
            );
        } catch (MqttException e) {
            throw new IllegalStateException(e.getMessage(), e);
        }
    }

    @Override
    public void mqttErrorOccurred(MqttException exception) {
        logger.error("An MQTT Exception occurred.", exception);
    }

    @Override
    public void messageArrived(String topic, MqttMessage message) { }

    @Override
    public void deliveryComplete(IMqttToken token) { }

    @Override
    public void authPacketArrived(int reasonCode, MqttProperties properties) { }
}
