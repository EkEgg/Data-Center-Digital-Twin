package br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.dataaccess.configurations;

import br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.dataaccess.daos.InMemoryFileInitializedSiteDao;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.File;

@Configuration
public class FileSiteConfiguration {

    @Value("${file-site.file-path}")
    private String filePath;

    @Bean
    public InMemoryFileInitializedSiteDao makeInMemoryFileInitializedSiteDao() {
        File file = new File(filePath);
        return new InMemoryFileInitializedSiteDao(file);
    }
}
