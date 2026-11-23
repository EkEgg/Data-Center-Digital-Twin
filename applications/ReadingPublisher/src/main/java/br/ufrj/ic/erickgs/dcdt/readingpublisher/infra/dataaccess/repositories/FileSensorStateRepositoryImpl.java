package br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.dataaccess.repositories;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.application.interfaces.SensorStateRepository;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.entities.SensorState;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.dataaccess.dtos.FileSensorState;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.dataaccess.mappings.FileMappings;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.Collection;

public class FileSensorStateRepositoryImpl implements SensorStateRepository {

    private final Collection<SensorState> sensorStates;

    public FileSensorStateRepositoryImpl(File file) {

        ObjectMapper mapper = new ObjectMapper();
        Collection<FileSensorState> fileSensorStates = mapper.readValue(file, new TypeReference<>(){});

        this.sensorStates = fileSensorStates.stream()
                .map(FileMappings::toSensorState)
                .toList();
    }

    @Override
    public Collection<SensorState> getSensorStates() {
        return sensorStates;
    }
}
