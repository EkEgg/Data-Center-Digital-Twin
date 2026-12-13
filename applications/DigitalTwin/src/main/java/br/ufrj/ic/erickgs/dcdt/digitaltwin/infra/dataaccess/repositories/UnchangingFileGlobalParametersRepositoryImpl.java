package br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.dataaccess.repositories;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces.GlobalParametersRepository;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.GlobalParameters;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.dataaccess.dtos.FileGlobalParameters;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.dataaccess.mappings.FileGlobalParametersMappings;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.Collection;

public class UnchangingFileGlobalParametersRepositoryImpl implements GlobalParametersRepository {

    private final GlobalParameters parameters;

    public UnchangingFileGlobalParametersRepositoryImpl(File file) {
        ObjectMapper mapper = new ObjectMapper();
        FileGlobalParameters fileParameters = mapper.readValue(file, FileGlobalParameters.class);
        parameters = FileGlobalParametersMappings.toGlobalParameters(fileParameters);
    }

    @Override
    public GlobalParameters getLatestGlobalParameters() {
        return parameters;
    }
}
