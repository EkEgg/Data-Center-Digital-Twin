package br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.dataaccess.configurations;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.dataaccess.repositories.UnchangingFileSiteSpecificationRepositoryImpl;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.File;

@Configuration
public class FileSiteSpecificationConfiguration {

    @Value("${file-site-specification.file-path}")
    private String filePath;

    @Bean
    public UnchangingFileSiteSpecificationRepositoryImpl makeFileSiteSpecificationRepository() {
        File file = new File(filePath);
        return new UnchangingFileSiteSpecificationRepositoryImpl(file);
    }
}
