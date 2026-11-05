package br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.initialization.mappings;

import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.interfaces.SensorStateService;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.sources.SensorStateReadingSource;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.sources.SineSamplingReadingSource;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.initialization.dtos.SensorStateReadingSourceDto;
import br.ufrj.ic.erickgs.dcdt.readingpublisher.infra.initialization.dtos.SineSamplingReadingSourceDto;

public class ReadingSourceMappings {

    public static SineSamplingReadingSource toSineSamplingReadingSource(
            SineSamplingReadingSourceDto dto
    ) {
        return new SineSamplingReadingSource(
                dto.measurement(),
                dto.sensor(),
                dto.timeMultiplier(),
                dto.timeOffset(),
                dto.sineMultiplier(),
                dto.sineOffset()
        );
    }

    public static SensorStateReadingSource toSensorStateReadingSource(
            SensorStateReadingSourceDto dto,
            SensorStateService sensorStateService
    ) {
        return new SensorStateReadingSource(
                dto.measurement(),
                dto.sensor(),
                sensorStateService
        );
    }

}
