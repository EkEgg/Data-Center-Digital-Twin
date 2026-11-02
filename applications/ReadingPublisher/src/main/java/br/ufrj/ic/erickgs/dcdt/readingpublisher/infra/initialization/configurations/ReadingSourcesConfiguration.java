package br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.initialization.configurations;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.sources.SensorStateReadingSource;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.sources.SineSamplingReadingSource;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.interfaces.ReadingSource;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.initialization.registrars.ReadingSourcesBeanRegistrar;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.springframework.boot.context.properties.bind.Binder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import tools.jackson.databind.*;
import tools.jackson.dataformat.yaml.YAMLMapper;

import java.io.File;
import java.util.Collection;

@Configuration
public class ReadingSourcesConfiguration {

    @JsonTypeInfo(use=JsonTypeInfo.Id.NAME, include= JsonTypeInfo.As.PROPERTY, property="type")
    @JsonSubTypes({
            @JsonSubTypes.Type(value=SineSamplingReadingSource.class, name="sine-sampling"),
            @JsonSubTypes.Type(value=SensorStateReadingSource.class, name="sensor-state")
    })
    private interface ReadingSourceMixin {}

    private static Collection<ReadingSource> readReadingSources(File file) {

        ObjectMapper mapper = YAMLMapper.builder()
                .addMixIn(ReadingSource.class, ReadingSourceMixin.class)
                .propertyNamingStrategy(PropertyNamingStrategies.KEBAB_CASE)
                .build();

        ObjectReader reader = mapper.readerFor(ReadingSource.class);

        try (MappingIterator<ReadingSource> sourceIterator = reader.readValues(file)) {
            return sourceIterator.readAll();
        }
    }

    @Bean
    public static ReadingSourcesBeanRegistrar makeReadingSourcesBeanRegistrar(Environment environment) {

        String filePath = Binder.get(environment)
                .bind("reading-sources.file-path", String.class)
                .get();
        File file = new File(filePath);

        Collection<ReadingSource> readingSources = readReadingSources(file);
        return new ReadingSourcesBeanRegistrar(readingSources);
    }
}
