package br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.initialization.registrars;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.interfaces.ReadingSource;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.interfaces.SensorStateService;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.sources.SensorStateReadingSource;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.sources.SineSamplingReadingSource;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.initialization.dtos.ReadingSourceDto;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.initialization.dtos.SensorStateReadingSourceDto;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.initialization.dtos.SineSamplingReadingSourceDto;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.initialization.mappings.ReadingSourceMappings;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.support.*;

import java.util.Collection;

public class ReadingSourcesBeanRegistrar implements BeanDefinitionRegistryPostProcessor {

    private final Collection<ReadingSourceDto> readingSourceDtos;
    private final Logger logger;

    public ReadingSourcesBeanRegistrar(Collection<ReadingSourceDto> readingSourceDtos) {
        this.readingSourceDtos = readingSourceDtos;
        this.logger = LoggerFactory.getLogger(ReadingSourcesBeanRegistrar.class);
    }

    @Override
    public void postProcessBeanDefinitionRegistry(@NonNull BeanDefinitionRegistry registry) {

        int i = 0;

        for (ReadingSourceDto readingSourceDto : readingSourceDtos) {

            String name = "ReadingSource_" + i;

            RootBeanDefinition definition = new RootBeanDefinition();

            Class<? extends ReadingSource> beanClass;
            InstanceSupplier<ReadingSource> supplier;


            switch (readingSourceDto) {

                case SineSamplingReadingSourceDto dto:
                    beanClass = SineSamplingReadingSource.class;
                    supplier = (RegisteredBean _) -> ReadingSourceMappings.toSineSamplingReadingSource(dto);
                    break;

                case SensorStateReadingSourceDto dto:
                    beanClass = SensorStateReadingSource.class;
                    supplier = (RegisteredBean bean) -> ReadingSourceMappings.toSensorStateReadingSource(
                            dto,
                            bean.getBeanFactory().getBean(SensorStateService.class)
                    );
                    break;

                default:
                    throw new IllegalStateException("Unexpected value: " + readingSourceDto);
            }

            definition.setBeanClass(beanClass);
            definition.setInstanceSupplier(supplier);
            registry.registerBeanDefinition(name, definition);
            i++;

            logger.info("Registered ReadingSource of type {}.", readingSourceDto.getClass().getSimpleName());
        }

        logger.info("Registered {} reading sources.", readingSourceDtos.size());
    }
}
