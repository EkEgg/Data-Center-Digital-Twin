package br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.dataaccess.mappings;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto.SensorStateParameters;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.entities.SensorState;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.dataaccess.dtos.FileSensorState;

public class FileMappings {

    public static SensorState toSensorState(FileSensorState fileSensorState) {

        SensorStateParameters parameters = new SensorStateParameters(
                fileSensorState.getParameters().getMinValueForAcceptance(),
                fileSensorState.getParameters().getMaxValueForAcceptance(),
                fileSensorState.getParameters().getMaxDeltaForAcceptance(),
                fileSensorState.getParameters().getMinSamplesForValidation(),
                fileSensorState.getParameters().isKeepReadingsNew()
        );

        SensorState sensorState = new SensorState(fileSensorState.getSensor(), parameters);

        if (fileSensorState.getInitialValue() != null) {

            if (parameters.minSamplesForValidation() != 1) {
                throw new IllegalStateException(
                        "initialValue may only be specified if minSamplesForValidation is 1 or unspecified."
                );
            }

            boolean accepted = sensorState.offer(fileSensorState.getInitialValue());
            if (!accepted) {
                throw new IllegalStateException(
                        "initialValue must be acceptable by the sensor state."
                );
            }
        }

        return sensorState;
    }

}
