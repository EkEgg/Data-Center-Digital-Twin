package br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.initialization.configurations;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.entities.SensorState;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.initialization.registrars.SensorStatesBeanRegistrar;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.springframework.boot.context.properties.bind.Binder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import tools.jackson.databind.MappingIterator;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.ObjectReader;
import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.dataformat.yaml.YAMLMapper;

import java.io.File;
import java.util.Collection;

@Configuration
public class SensorStatesConfiguration {

    @JsonIgnoreProperties(value={"sample", "last-offered", "samples-for-validation"})
    private static abstract class SensorStateMixin {
        @JsonCreator
        public SensorStateMixin(
                String sensor,
                String measurement,
                Double minValueForAcceptance,
                Double maxValueForAcceptance,
                Double minDifferenceForAcceptance,
                Double maxDifferenceForAcceptance,
                Integer minSamplesForValidation
        ) { }
    }

    private static Collection<SensorState> readSensorStates(File file) {

        ObjectMapper mapper = YAMLMapper.builder()
                .addMixIn(SensorState.class, SensorStateMixin.class)
                .propertyNamingStrategy(PropertyNamingStrategies.KEBAB_CASE)
                .build();

        ObjectReader reader = mapper.readerFor(SensorState.class);

        try (MappingIterator<SensorState> sourceIterator = reader.readValues(file)) {
            return sourceIterator.readAll();
        }
    }

    @Bean
    public static SensorStatesBeanRegistrar makeSensorStatesBeanRegistrar(Environment environment) {

        String filePath = Binder.get(environment)
                .bind("sensor-states.file-path", String.class)
                .get();
        File file = new File(filePath);

        Collection<SensorState> sensorStates = readSensorStates(file);
        return new SensorStatesBeanRegistrar(sensorStates);
    }
}
