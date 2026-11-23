package br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.dataaccess.configuration;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.dataaccess.repositories.FileSensorStateRepositoryImpl;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.File;

@Configuration
public class SensorStatesFileConfiguration {

    @Value("${sensor-states.file-path}")
    private String filePath;

    @Bean
    public FileSensorStateRepositoryImpl makeFileSensorStateRepository() {
        File file = new File(filePath);
        return new FileSensorStateRepositoryImpl(file);
    }
}
