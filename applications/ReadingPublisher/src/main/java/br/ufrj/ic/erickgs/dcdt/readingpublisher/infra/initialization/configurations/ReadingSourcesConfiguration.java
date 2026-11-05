package br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.initialization.configurations;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.initialization.dtos.ReadingSourceDto;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.initialization.dtos.SensorStateReadingSourceDto;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.initialization.dtos.SineSamplingReadingSourceDto;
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
            @JsonSubTypes.Type(value=SineSamplingReadingSourceDto.class, name="sine-sampling"),
            @JsonSubTypes.Type(value=SensorStateReadingSourceDto.class, name="sensor-state")
    })
    private interface ReadingSourceDtoMixin {}

    private static Collection<ReadingSourceDto> readReadingSources(File file) {

        ObjectMapper mapper = YAMLMapper.builder()
                .addMixIn(ReadingSourceDto.class, ReadingSourceDtoMixin.class)
                .propertyNamingStrategy(PropertyNamingStrategies.KEBAB_CASE)
                .build();

        ObjectReader reader = mapper.readerFor(ReadingSourceDto.class);

        try (MappingIterator<ReadingSourceDto> sourceIterator = reader.readValues(file)) {
            return sourceIterator.readAll();
        }
    }

    @Bean
    public static ReadingSourcesBeanRegistrar makeReadingSourcesBeanRegistrar(Environment environment) {

        String filePath = Binder.get(environment)
                .bind("reading-sources.file-path", String.class)
                .get();
        File file = new File(filePath);

        Collection<ReadingSourceDto> readingSources = readReadingSources(file);
        return new ReadingSourcesBeanRegistrar(readingSources);
    }
}
