package br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.dataaccess.configurations;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.dataaccess.repositories.UnchangingFileSiteParametersRepositoryImpl;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.dataaccess.repositories.UnchangingFileSiteSpecificationRepositoryImpl;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.File;

@Configuration
public class FileSiteParametersSpecificationConfiguration {

    @Value("${file-site-parameters.file-path}")
    private String filePath;

    @Bean
    public UnchangingFileSiteParametersRepositoryImpl makeFileSiteParametersRepository() {
        File file = new File(filePath);
        return new UnchangingFileSiteParametersRepositoryImpl(file);
    }
}
