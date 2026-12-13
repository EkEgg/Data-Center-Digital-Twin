package br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.dataaccess.mappings;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.GlobalParameters;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.dataaccess.dtos.FileGlobalParameters;

import java.time.Duration;

public class FileGlobalParametersMappings {

    public static GlobalParameters toGlobalParameters(FileGlobalParameters fileGlobalParameters) {
        return new GlobalParameters(
                fileGlobalParameters.temperatureSafetyMargin(),
                Duration.ofNanos((long) (fileGlobalParameters.criticalTargetTime() * 1_000_000_000)),
                Duration.ofNanos((long) (fileGlobalParameters.nonCriticalTimeTargetTime() * 1_000_000_000))
        );
    }
}
