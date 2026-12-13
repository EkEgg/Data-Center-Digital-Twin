package br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.dataaccess.configurations;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.dataaccess.repositories.UnchangingFileGlobalParametersRepositoryImpl;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.dataaccess.repositories.UnchangingFileSiteParametersRepositoryImpl;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.File;

@Configuration
public class FileGlobalParametersSpecificationConfiguration {

    @Value("${file-global-parameters.file-path}")
    private String filePath;

    @Bean
    public UnchangingFileGlobalParametersRepositoryImpl makeFileGlobalParametersRepository() {
        File file = new File(filePath);
        return new UnchangingFileGlobalParametersRepositoryImpl(file);
    }
}
