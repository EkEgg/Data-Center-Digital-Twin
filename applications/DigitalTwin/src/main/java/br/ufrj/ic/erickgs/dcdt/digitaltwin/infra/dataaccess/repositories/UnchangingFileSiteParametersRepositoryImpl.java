package br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.dataaccess.repositories;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces.SiteParametersRepository;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces.SiteSpecificationRepository;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.SiteParameter;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.sitespecification.SiteSpecification;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class UnchangingFileSiteParametersRepositoryImpl implements SiteParametersRepository {

    private final Collection<SiteParameter> parameters;

    public UnchangingFileSiteParametersRepositoryImpl(File file) {
        ObjectMapper mapper = new ObjectMapper();
        this.parameters = mapper.readValue(file, new TypeReference<Collection<SiteParameter>>() {});
    }

    @Override
    public Collection<SiteParameter> getLatestParameters(Collection<String> parameterNames) {
        Set<String> parameterNamesSet = new HashSet<>(parameterNames);
        return parameters.stream().filter(p -> parameterNamesSet.contains(p.name())).toList();
    }
}
