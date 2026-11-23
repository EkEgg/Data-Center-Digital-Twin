package br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.dataaccess.repositories;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces.SiteSpecificationRepository;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.sitespecification.SiteSpecification;
import tools.jackson.databind.ObjectMapper;

import java.io.File;

public class UnchangingFileSiteSpecificationRepositoryImpl implements SiteSpecificationRepository {

    private final SiteSpecification siteSpecification;

    public UnchangingFileSiteSpecificationRepositoryImpl(File file) {
        ObjectMapper mapper = new ObjectMapper();
        this.siteSpecification = mapper.readValue(file, SiteSpecification.class);
    }

    @Override
    public SiteSpecification getSiteSpecification() {
        return siteSpecification;
    }
}
