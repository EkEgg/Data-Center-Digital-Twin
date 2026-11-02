package br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.initialization.registrars;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.interfaces.ReadingSource;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.BeanDefinitionRegistryPostProcessor;
import org.springframework.beans.factory.support.RootBeanDefinition;

import java.util.Collection;

public class ReadingSourcesBeanRegistrar implements BeanDefinitionRegistryPostProcessor {

    private final Collection<ReadingSource> readingSources;
    private final Logger logger;

    public ReadingSourcesBeanRegistrar(Collection<ReadingSource> readingSources) {
        this.readingSources = readingSources;
        this.logger = LoggerFactory.getLogger(ReadingSourcesBeanRegistrar.class);
    }

    @Override
    public void postProcessBeanDefinitionRegistry(@NonNull BeanDefinitionRegistry registry) {

        int i = 0;

        for (ReadingSource readingSource : readingSources) {

            String name = "ReadingSource_" + i;

            RootBeanDefinition definition = new RootBeanDefinition();
            definition.setBeanClass(readingSource.getClass());
            definition.setInstanceSupplier(() -> readingSource);

            registry.registerBeanDefinition(name, definition);
            i++;

            logger.info("Registered ReadingSource of type {}.", readingSource.getClass().getSimpleName());
        }

        logger.info("Registered {} reading sources.", readingSources.size());
    }
}
