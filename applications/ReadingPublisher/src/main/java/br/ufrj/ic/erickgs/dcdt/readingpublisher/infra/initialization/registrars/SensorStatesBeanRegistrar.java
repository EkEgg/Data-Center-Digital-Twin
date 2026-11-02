package br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.initialization.registrars;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.entities.SensorState;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.BeanDefinitionRegistryPostProcessor;
import org.springframework.beans.factory.support.RootBeanDefinition;

import java.util.Collection;

public class SensorStatesBeanRegistrar implements BeanDefinitionRegistryPostProcessor {

    private final Collection<SensorState> sensorStates;
    private final Logger logger;

    public SensorStatesBeanRegistrar(Collection<SensorState> sensorStates) {
        this.sensorStates = sensorStates;
        this.logger = LoggerFactory.getLogger(SensorStatesBeanRegistrar.class);
    }

    @Override
    public void postProcessBeanDefinitionRegistry(@NonNull BeanDefinitionRegistry registry) {

        int i = 0;

        for (SensorState sensorState : sensorStates) {

            String name = "SensorState_" + i;

            RootBeanDefinition definition = new RootBeanDefinition();
            definition.setBeanClass(sensorState.getClass());
            definition.setInstanceSupplier(() -> sensorState);

            registry.registerBeanDefinition(name, definition);
            i++;

            logger.info(
                    "Registered sensor state. Measurement: {}. Sensor: {}.",
                    sensorState.measurement(),
                    sensorState.sensor()
            );
        }

        logger.info("Registered {} sensor states.", sensorStates.size());
    }
}
